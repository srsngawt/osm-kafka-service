package com.springboot.osm.Service;

import com.springboot.osm.Entity.User;
import com.springboot.osm.Kafka.Producer.UserEventProducer;
import com.springboot.osm.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;
    private final UserEventProducer userEventProducer;

    public User createUser(String name, String email){
        User user = new User();
        user.setName(name);
        user.setEmail(email);

        User savedUser = userRepo.save(user);

        userEventProducer.produceUserEvent(savedUser.getId());

        return savedUser;
    }
}
