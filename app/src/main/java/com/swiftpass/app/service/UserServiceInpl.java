package com.swiftpass.app.service;

import java.lang.foreign.Linker.Option;
import java.nio.file.OpenOption;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swiftpass.app.exception.UserAlreadyExistException;
import com.swiftpass.app.model.Users;
import com.swiftpass.app.repository.UserRepository;

@Service
public class UserServiceInpl implements UserService {

    @Autowired
    UserRepository userRepo;

    @Override
    public List<Users> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public Users findUserById(int id) {
        Optional<Users> user = userRepo.findById(id);
        if(user.isPresent()){
            return user.get();
        }
        return null;
       
    }

    @Override
    public Users addUser(Users u) throws UserAlreadyExistException {
        Users user = findUserById(u.getUserId());
		
		if(user != null)
		{
			throw new UserAlreadyExistException();
		}
		else
		{
			return userRepo.save(u);
		}
    }

    @Override
    public Users updateUsers(Users e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateUsers'");
    }

    @Override
    public boolean deleteUser(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteUser'");
    }
    
    
}
