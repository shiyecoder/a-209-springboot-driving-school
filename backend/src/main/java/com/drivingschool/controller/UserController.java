package com.drivingschool.controller;

import com.drivingschool.common.Result;
import com.drivingschool.entity.User;
import com.drivingschool.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody User user) {
        try {
            Map<String, Object> data = userService.login(user.getUsername(), user.getPassword());
            return Result.success("登录成功", data);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        try {
            User registeredUser = userService.register(user);
            return Result.success("注册成功", registeredUser);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/info/{userId}")
    public Result<Map<String, Object>> getUserInfo(@PathVariable Integer userId) {
        Map<String, Object> data = userService.getUserInfo(userId);
        return Result.success(data);
    }

    @GetMapping("/list")
    public Result<List<User>> getUserList(@RequestParam(required = false) Integer roleId,
                                          @RequestParam(required = false) String keyword) {
        List<User> list = userService.getUserList(roleId, keyword);
        return Result.success(list);
    }

    @PutMapping("/update")
    public Result<String> updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/delete/{userId}")
    public Result<String> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return Result.success("删除成功", null);
    }

    @PutMapping("/status/{userId}")
    public Result<String> updateStatus(@PathVariable Integer userId, @RequestParam Integer status) {
        userService.updateStatus(userId, status);
        return Result.success("状态更新成功", null);
    }
}




