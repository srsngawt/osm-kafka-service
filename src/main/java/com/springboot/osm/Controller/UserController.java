package com.springboot.osm.Controller;

import com.springboot.osm.Dto.UserRequest;
import com.springboot.osm.Entity.User;
import com.springboot.osm.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/User")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path="/create")
    public User create(@RequestBody UserRequest userRequest){
        return userService.createUser(userRequest.getName(), userRequest.getEmail());
    }
}
