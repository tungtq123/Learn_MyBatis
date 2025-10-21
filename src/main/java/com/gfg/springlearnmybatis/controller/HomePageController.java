package com.gfg.springlearnmybatis.controller;


import com.gfg.springlearnmybatis.mapper.UserMapper;
import com.gfg.springlearnmybatis.model.User;
import com.gfg.springlearnmybatis.model.UserExample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;


@Controller
public class HomePageController {
    @Autowired
    UserMapper userMapper;

    @GetMapping("/")
    public ModelAndView index(){
        ModelAndView modelAndView = new ModelAndView("index");

        UserExample example = new UserExample();
        example.createCriteria().andIdEqualTo((long)1).andUserNameEqualTo("Nguyen Van A");

        List<User> users = userMapper.selectByExample(example);

        users.forEach(user -> System.out.println(user.getFullName()));

        return modelAndView;
    }
}

