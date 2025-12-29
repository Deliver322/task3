package com.deliver.task3.entity;

import java.util.Objects;
import java.util.concurrent.Callable;

public class User implements Callable<String> {
    private int userId;
    private boolean isUploading;
    private int fileSize;
    private final CustomServer server = CustomServer.getInstance();

    public User(int userId, boolean isUploaded, int fileSize) {
        this.userId = userId;
        this.isUploading = isUploaded;
        this.fileSize = fileSize;
    }

    @Override
    public String call() throws Exception {
        server.executeRequest(this);
        return String.format("User %d request executed", userId);
    }

    public int getUserId() {
        return userId;
    }

    public boolean isUploading() {
        return isUploading;
    }

    public int getFileSize() {
        return fileSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("User{");
        sb.append("userId=").append(userId);
        sb.append(", isUploaded=").append(isUploading);
        sb.append(", fileSize=").append(fileSize);
        sb.append('}');
        return sb.toString();
    }
}
