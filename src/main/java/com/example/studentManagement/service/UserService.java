package com.example.studentManagement.service;

import com.example.studentManagement.model.Standard;
import com.example.studentManagement.model.Subject;
import com.example.studentManagement.model.User;
import com.example.studentManagement.repository.StandardRepo;
import com.example.studentManagement.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    public UserRepo userRepo;

    @Autowired
    public StandardRepo standardRepo;

    public ResponseEntity<User> register(User user){

        Optional<User> userExists = userRepo.findByEmail(user.getEmail());

        if(userExists.isPresent()){
            return new ResponseEntity<>(userExists.get(), HttpStatusCode.valueOf(403));
        }
        Standard s = standardRepo.findById(1)
                .orElseThrow(() -> new RuntimeException("Standard not found"));
        user.setStandard(s);
        userRepo.save(user);
        userRepo.save(user);
        return new ResponseEntity<>(user, HttpStatusCode.valueOf(200));
    }

    public ResponseEntity<User> login(User user){
        Optional<User> responce = userRepo.findByEmail(user.getEmail());
        if(responce.isEmpty()){
            return new ResponseEntity<>(user , HttpStatusCode.valueOf(403));
        }

        String currPassword = user.getPassword();
        if(Objects.equals(responce.get().getPassword(), currPassword)){
            return new ResponseEntity<>(user, HttpStatusCode.valueOf(200));
        }

        return new ResponseEntity<>(user, HttpStatusCode.valueOf(403));
    }

}
