package org.example;

import java.util.List;
import java.util.Objects;

public class User
{
    private String userId;

    private String name;

    private List<Subscription> subscriptions;

    public User(String userId, String name, List<Subscription> subscriptions) {
        this.userId = userId;
        this.name = name;
        this.subscriptions = subscriptions;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId) && Objects.equals(name, user.name) && Objects.equals(subscriptions, user.subscriptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, name, subscriptions);
    }
}
