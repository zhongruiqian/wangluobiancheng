
package com.example.ecommerce.service;

import com.example.ecommerce.dto.LoginDTO;
import com.example.ecommerce.entity.User;

public interface UserService {
    String login(LoginDTO dto);
    User register(User user);
    User getUserById(Long id);
    User getById(Long id);
}
