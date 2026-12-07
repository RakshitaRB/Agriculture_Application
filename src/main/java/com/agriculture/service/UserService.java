
package com.agriculture.service;

import java.util.List;
import java.util.Optional;

import com.agriculture.entity.User;
import com.agriculture.request.LoginRequest;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserById(Integer id);

    void deleteUser(Integer id);

    User ulogin(LoginRequest lrequest);

    boolean emailExists(String email);
}
