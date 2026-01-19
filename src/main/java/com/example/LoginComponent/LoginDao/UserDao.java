package com.example.LoginComponent.LoginDao;

import com.example.LoginComponent.LoginModel.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDao {
    public List getAdminUserList(){
        List<User> adminUserList = new ArrayList();
        User user1 = new User(1L, "Vishnu", "Priya", "Pune");
        User user2 = new User(2L, "Radha", "Rani", "Nashik");
        User user3 = new User(3L, "Krishan", "Vasudev", "Puri");
        User user4 = new User(4L, "Laxmi", "Narayan", "Odisha");
        adminUserList.add(user1);
        adminUserList.add(user2);
        adminUserList.add(user3);
        adminUserList.add(user4);
        return adminUserList;
    }
}
