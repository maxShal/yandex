package org.example;

import java.util.Objects;

public class Subscription
{
    private Subscribe status;
    private String topic;

    public Subscription(String topic, Subscribe status) {
        this.topic = topic;
        this.status = status;
    }

    public Subscribe getStatus() {
        return status;
    }

    public void setStatus(Subscribe status) {
        this.status = status;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Subscription that = (Subscription) o;
        return status == that.status && Objects.equals(topic, that.topic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, topic);
    }

    @Override
    public String toString() {
        return "Subscription{" +
                "status=" + status +
                ", topic='" + topic + '\'' +
                '}';
    }
}
