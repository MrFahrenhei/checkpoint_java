package com.beraldo.checkpointjava.service;

import com.beraldo.checkpointjava.dto.UserRequest;
import com.beraldo.checkpointjava.dto.UserResponse;
import com.beraldo.checkpointjava.exception.NotFoundException;
import com.beraldo.checkpointjava.persistence.entity.User;
import com.beraldo.checkpointjava.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void createUser(UserRequest user){
        boolean alreadyExists = userRepository.existsByEmail(user.email());
        if(!alreadyExists){
            throw new IllegalArgumentException("Already exists this email");
        }
        userRepository.save(new User(user.name(), user.email()));
    }

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll().stream().map(UserResponse::new).toList();
    }

    public UserResponse getUser(Long id){
        return userRepository.findById(id).stream().findFirst().map(UserResponse::new).orElse(null);
    }

    @Transactional
    public void updateUser(Long userId, UserRequest request){
        User user = userRepository.findById(userId).orElseThrow(()->new NotFoundException("User id "+userId+" not found"));

        if(userRepository.existsByEmailAndIdNot(request.email(), userId)) {
            throw new IllegalArgumentException("email already taken");
        }

        user.update(request.name(), request.email());
    }

    @Transactional
    public void activateUser(@PathVariable("id") Long userId){
        User user = userRepository.findById(userId).orElseThrow(()->new NotFoundException("User id "+userId+" not found"));
        user.activate();
    }

    @Transactional
    public void deactivateUser(@PathVariable("id") Long userId){
        //TODO can't deactivate if reservation is active
        User user = userRepository.findById(userId).orElseThrow(()->new NotFoundException("User id "+userId+" not found"));
        user.deativate();
    }

}
