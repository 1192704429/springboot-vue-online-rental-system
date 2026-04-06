package com.house.api.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.HomeownerDTO;
import com.house.api.dto.UsersDTO;
import com.house.api.service.HomeownerService;
import com.house.api.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @description: 后台管理登录控制器
 * @author: wuming
 * @Create: 2023.03.24 10:19:48
 */
@RestController
@RequestMapping("/user")
public class UserLoginController {

    @Autowired
    private HomeownerService homeownerService;

    @Autowired
    private UsersService usersService;

    @PostMapping("/login")
    public ReturnMsg login(@RequestBody Map<String, String> param) throws Exception {
        String type = param.get("type");
        String account = param.get("account");
        String password = param.get("password");
        // 房主
        if (Integer.parseInt(type) == 0) {
            HomeownerDTO homeownerDTO = new HomeownerDTO();
            homeownerDTO.setUsername(account);
            homeownerDTO.setPassword(password);
            List<HomeownerDTO> homeownerDTOS = homeownerService.findList(homeownerDTO);
            if (CollectionUtil.isEmpty(homeownerDTOS)) throw new Exception("账号或密码有误~");
            HomeownerDTO dto = homeownerDTOS.get(0);
            dto.setPassword("");
            dto.setType(0L);
            return ReturnMsg.ok(dto);
        } else {
            UsersDTO usersDTO = new UsersDTO();
            usersDTO.setUsername(account);
            usersDTO.setPassword(password);
            List<UsersDTO> usersDTOS = usersService.findList(usersDTO);
            if (CollectionUtil.isEmpty(usersDTOS)) throw new Exception("账号或密码有误~");
            UsersDTO dto = usersDTOS.get(0);
            dto.setPassword("");
            dto.setType(1L);
            return ReturnMsg.ok(dto);
        }

    }


    @PostMapping("/register")
    public ReturnMsg register(@RequestBody Map<String, String> param) throws Exception {
        String type = param.get("type");
        String account = param.get("account");
        String password = param.get("password");
        // 房主
        if (Integer.parseInt(type) == 0) {
            HomeownerDTO homeownerDTO = new HomeownerDTO();
            homeownerDTO.setUsername(account);
            List<HomeownerDTO> homeownerDTOS = homeownerService.findList(homeownerDTO);
            if (CollectionUtil.isNotEmpty(homeownerDTOS)) throw new Exception("当前账号已存在~");
            homeownerDTO.setHomeownerName("房主" + account);
            homeownerDTO.setPassword(password);
            homeownerDTO.setCreateTime(new Date());
            homeownerDTO.setHeaderImg("https://code-grade-server-prd.oss-cn-shenzhen.aliyuncs.com/2023-02-24/f028750a-5ecd-4e8c-89fd-032774256db8_727c582cdf6e7931366fcd774ada8c6.jpg");
            homeownerService.save(homeownerDTO);
        }
        // 用户
        else {
            UsersDTO usersDTO = new UsersDTO();
            usersDTO.setUsername(account);
            List<UsersDTO> usersDTOS = usersService.findList(usersDTO);
            if (CollectionUtil.isNotEmpty(usersDTOS)) throw new Exception("当前账号已存在~");
            usersDTO.setPassword(password);
            usersDTO.setCreateTime(new Date());
            usersDTO.setNickName("用户" + account);
            usersDTO.setHeaderImg("https://code-grade-server-prd.oss-cn-shenzhen.aliyuncs.com/2023-02-24/0dec73ce-a33c-4697-8c89-91b4e8e1b86d_1.jpg");
            usersService.save(usersDTO);
        }
        return ReturnMsg.ok();
    }

    public static void main(String[] args){
        System.out.println(55 % 53);
    }

}
