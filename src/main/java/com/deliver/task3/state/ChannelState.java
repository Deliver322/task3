package com.deliver.task3.state;

import com.deliver.task3.entity.CustomChannel;
import com.deliver.task3.entity.User;

public interface ChannelState {
    void takeChannel(CustomChannel channel, User user);
    void releaseChannel(CustomChannel channel, User user);
    boolean isAvailable();
}
