package com.deliver.task3.entity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CustomServer {

    private static final Logger logger = LogManager.getLogger();
    private static final Lock lock = new ReentrantLock();
    private static CustomServer instance;
    private final List<CustomChannel> channels = new ArrayList<>();
    private final int MAX_STORAGE_SIZE = 1024;
    private final AtomicInteger currentStorageSize = new AtomicInteger();

    private CustomServer() {
        for (int i = 1; i <= 3; i++) {
            channels.add(new CustomChannel(i));
        }
    }

    public static CustomServer getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) {
                    instance = new CustomServer();
                    logger.info("Created CustomServer instance");
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }



    public void executeRequest(User user) {
        lock.lock();
        try {
            logger.info("Processing request for User {}, File size: {})", user.getUserId(), user.getFileSize());
            boolean isUploaded = false;

            boolean isChannelTaken = false;

            for (CustomChannel channel : channels) {
                if (channel.isAvailable()) {
                    if (user.isUploading()) {
                        if (currentStorageSize.get() + user.getFileSize() > MAX_STORAGE_SIZE) {
                            logger.warn("Not enough space on server fo User {}, Max: {}, Current: {}",
                                    user.getUserId(), MAX_STORAGE_SIZE, currentStorageSize.get() + user.getFileSize());
                            return;
                        }
                    }
                    channel.takeChannel(user);
                    isChannelTaken = true;

                    try {
                        logger.info("Downloading for User {}, File size: {})", user.getUserId(), user.getFileSize());
                        TimeUnit.SECONDS.sleep(2);

                        if (user.isUploading()) {
                            int newSize = currentStorageSize.addAndGet(user.getFileSize());
                            logger.info("Finished Uploading to Server, File size: {}/{}", newSize, MAX_STORAGE_SIZE);
                        } else {
                            logger.info("Finished Downloading for User {}, File size: {}", user.getUserId(), user.getFileSize());
                        }
                    } catch (InterruptedException e) {
                        logger.error(e.getMessage());
                        Thread.currentThread().interrupt();
                    } finally {
                        channel.releaseChannel(user);
                    }
                    break;
                }
            }

            if (!isChannelTaken) {
                logger.info("No free channels available");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    logger.error(e.getMessage());
                }
            }
        } finally {
            lock.unlock();
        }
    }


}
