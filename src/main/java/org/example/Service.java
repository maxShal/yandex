package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Service implements SubscriptionService {

    private HashMap<String, User> users = new HashMap<>();

    @Override
    public void subscribe(String userId, String topic)
    {
        User subUser = users.get(userId);
        if(subUser == null)
        {
            throw new IllegalArgumentException("Нет пользователя с ID: " + userId);
        }
        List<Subscription> subs = subUser.getSubscriptions();
        for(Subscription s: subs)
        {
            if(s.getTopic().equals(topic))
            {
                s.setStatus(Subscribe.ACTIVE);
                return;
            }
        }
        subs.add(new Subscription(topic, Subscribe.ACTIVE));



    }
    @Override
    public void unsubscribe(String userId, String topic){
        User subUser = users.get(userId);
        if(subUser == null)
        {
            throw new IllegalArgumentException("Нет пользователя с ID: " + userId);
        }
        List<Subscription> subs = subUser.getSubscriptions();
        for(Subscription s: subs)
        {
            if(s.getTopic().equals(topic))
            {
                s.setStatus(Subscribe.INACTIVE);
                return;
            }
        }

    }
    @Override
    public List<String> getActiveSubscriptions(String userId){
        User subUser = users.get(userId);
        List<String> listOfTopics= new ArrayList<>();
        if(subUser == null)
        {
            throw new IllegalArgumentException("Нет пользователя с ID: " + userId);
        }
        List<Subscription> subs = subUser.getSubscriptions();
        for(Subscription s: subs)
        {
            if(s.getStatus().equals(Subscribe.ACTIVE))
            {
                listOfTopics.add(s.getTopic());
            }
        }
        return listOfTopics;
    }

    public void addUser(User user)
    {
        users.put(user.getUserId(), user);

    }
}
