package org.example;

import java.util.List;

public interface SubscriptionService
{
    void subscribe(String userId, String topic);
    void unsubscribe(String userId, String topic);
    List<String> getActiveSubscriptions(String userId);
}
