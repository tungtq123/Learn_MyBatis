package com.gfg.springlearnmybatis.controller;


import com.gfg.springlearnmybatis.mapper.UserMapper;
import com.gfg.springlearnmybatis.model.User;
import com.gfg.springlearnmybatis.model.UserExample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
public class HomePageController {
    @Autowired
    UserMapper userMapper;

    @GetMapping("/")
    public ModelAndView index(){
        ModelAndView modelAndView = new ModelAndView("index");

        Map<String, Object> param = new HashMap<>();
        param.put("userName", "Nguyen Van A");
        param.put("id", 2);

        List<Map<String,Object>> listUser = userMapper.getAllUser(param);

        for(Map<String, Object> value : listUser) {
            System.out.println("Check: " + value.get("full_name"));
        }

        return modelAndView;
    }
}

