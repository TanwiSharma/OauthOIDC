package com.example.LoginComponent.LoginController;
import com.example.LoginComponent.LoginModel.User;
import com.example.LoginComponent.LoginService.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

/*pain login controller*/
@RestController
public class PlainLogin {
    @Autowired
    AdminUserService adminUserService;
    @RequestMapping("/userlogin")
    public ModelAndView userlogin(ModelAndView model) {

        model.setViewName("userlogin");
        //System.out.println(adminUserService.getAdminList());
        model.addObject("users", adminUserService.getAdminList());
        System.out.println(model);
        return model;
    }

    @RequestMapping("/view-user")
    public List<User> viewuser() {
        List<User> adminList = adminUserService.getAdminList();
        return adminList;
    }

    @RequestMapping("/view-items")
    public ModelAndView viewBooks(ModelAndView model) {

        model.setViewName("view-items");
        //model.addObject("items", itemService.getAll());
        return model;
    }
}
