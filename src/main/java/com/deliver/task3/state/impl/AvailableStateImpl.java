package com.deliver.task3.state.impl;

import com.deliver.task3.entity.CustomChannel;
import com.deliver.task3.entity.User;
import com.deliver.task3.state.ChannelState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class AvailableStateImpl implements ChannelState {

    private static final Logger logger = LogManager.getLogger();

    @Override
    public void takeChannel(CustomChannel channel, User user) {
        channel.setState(new TakenStateImpl());
        logger.info("User {} has taken channel {}", user.getUserId(), channel.getChannelId());
    }

    @Override
    public void releaseChannel(CustomChannel channel, User user) {
        logger.info("Channel {} is available", channel.getChannelId());
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
