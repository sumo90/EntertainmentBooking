package com.entertainment.booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.entertainment.booking.model.Users;
import com.entertainment.booking.repository.UsersRepository;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UsersRepository usersRepository;

    public Users registerUser(Users user) {
        user.setRole("USER");
        return usersRepository.save(user);
    }

    public Users login(String email, String password) {
        Optional<Users> userOpt = Optional.of(usersRepository.findByEmail(email));
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt.get();
        }
        return null;
    }
}
