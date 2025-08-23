package com.swiftpass.app.service;

import java.util.List;

import com.swiftpass.app.exception.UserAlreadyExistException;
import com.swiftpass.app.model.Users;

public interface UserService {
    // GET
    List<Users> getAllUsers();
    Users findUserById(int id);

    // POST
    Users addUser(Users u) throws UserAlreadyExistException;

    // PUT
    Users updateUsers(Users e);

    // DELETE
    boolean deleteUser(int id);

}
