package org.example.jpaproject.board.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpaproject.board.domain.User;
import org.example.jpaproject.board.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 회원 등록 폼
    @GetMapping("/add")
    public String addUserForm(Model model) {
        model.addAttribute("user", new User());
        return "user/addform";
    }

    // 회원 등록 처리
    @PostMapping("/add")
    public String addUser(@RequestParam("name") String name,
                          @RequestParam("email") String email) {
        userService.createUser(name, email);
        return "redirect:/user";
    }

    // 전체 조회
    @GetMapping
    public String usersList(Model model) {
        List<User> users = userService.getUsers();
        model.addAttribute("users", users);
        return "user/list";
    }

    // 상세보기(수정) 폼
    @GetMapping("/{id}")
    public String showUserDetail(@PathVariable Long id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        return "user/user";
    }

    // 삭제
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/user";
    }

    // 수정
    @PostMapping("/{id}/update")
    public String updateUser(@PathVariable Long id,
                             @RequestParam("name") String name,
                             @RequestParam("email") String email) {
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        userService.updateUser(user);
        return "redirect:/user";
    }
}