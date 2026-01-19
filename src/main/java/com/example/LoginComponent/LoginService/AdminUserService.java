package com.example.LoginComponent.LoginService;

import com.example.LoginComponent.LoginDao.UserDao;
import com.example.LoginComponent.LoginModel.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserService {

    public List<User> getAdminList() {
        UserDao userDao = new UserDao();
        return userDao.getAdminUserList();
    }
}
