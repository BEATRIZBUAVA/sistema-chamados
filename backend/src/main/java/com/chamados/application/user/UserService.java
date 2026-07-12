package com.chamados.application.user;

import com.chamados.domain.shared.DomainException;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new DomainException("Usuario nao encontrado: " + id));
    }
}
