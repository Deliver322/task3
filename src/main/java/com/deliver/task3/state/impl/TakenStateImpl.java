package com.deliver.task3.state.impl;

import com.deliver.task3.entity.CustomChannel;
import com.deliver.task3.entity.User;
import com.deliver.task3.state.ChannelState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TakenStateImpl implements ChannelState {

    private static final Logger logger = LogManager.getLogger(TakenStateImpl.class);

    @Override
    public void takeChannel(CustomChannel channel, User user) {
        logger.info("Channel {} is taken", channel.getChannelId());
    }

    @Override
    public void releaseChannel(CustomChannel channel, User user) {
        channel.setState(new AvailableStateImpl());
        logger.info("User {} released Channel {}", user.getUserId(), channel.getChannelId());
    }

    @Override
    public boolean isAvailable() {
        return false;
    }
}
