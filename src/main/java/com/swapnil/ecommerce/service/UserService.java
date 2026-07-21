package com.swapnil.ecommerce.service;

import com.swapnil.ecommerce.Entity.*;
import java.util.Optional;

public interface UserService {
    User registerUser(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
