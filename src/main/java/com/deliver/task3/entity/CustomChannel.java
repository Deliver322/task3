package com.deliver.task3.entity;

import com.deliver.task3.state.ChannelState;
import com.deliver.task3.state.impl.AvailableStateImpl;

import java.util.Objects;

public class CustomChannel {
    private int channelId;
    private ChannelState state = new AvailableStateImpl();

    public CustomChannel(int channelId) {
        this.channelId = channelId;
    }

    public void setState(ChannelState state) {
        this.state = state;
    }

    public int getChannelId() {
        return channelId;
    }

    public void takeChannel(User user) {
        state.takeChannel(this, user);
    }

    public void releaseChannel(User user) {
        state.releaseChannel(this, user);
    }

    public boolean isAvailable(){
        return state.isAvailable();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomChannel channel = (CustomChannel) o;
        return channelId == channel.channelId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(channelId);
    }

    @Override
    public String toString() {
        return "CommunicationChannel{id=" + channelId + '}';
    }
}
