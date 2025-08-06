package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    Service service = new Service();

    User user = new User("1", "Vasya", new ArrayList<>());
    @Test
    void subscribe() {
        service.addUser(user);
        service.subscribe("1", "topic");
        //System.out.println(user.getSubscriptions());
        System.out.println(service.getActiveSubscriptions(user.getUserId()));
    }

    @Test
    void unsubscribe() {
        service.addUser(user);
        service.unsubscribe("1", "topic");
        System.out.println(user.getSubscriptions());
    }

    @Test
    void getActiveSubscriptions() {
        service.addUser(user);
        service.getActiveSubscriptions(user.getUserId());

    }
}