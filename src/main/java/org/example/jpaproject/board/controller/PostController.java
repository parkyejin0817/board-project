package org.example.jpaproject.board.controller;


import lombok.RequiredArgsConstructor;
import org.example.jpaproject.board.domain.Posts;
import org.example.jpaproject.board.domain.User;
import org.example.jpaproject.board.service.PostService;
import org.example.jpaproject.board.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final UserService userService;

    // 게시글 등록 폼
    @GetMapping("/add")
    public String addPostForm(Model model) {
        model.addAttribute("post", new Posts());
        List<User> users = userService.getUsers();
        model.addAttribute("users", users);
        return "post/addform";
    }

    // 게시글 등록 처리
    @PostMapping("/add")
    public String addPost(@RequestParam("text") String text,
                          @RequestParam("authorId") Long authorId) {
        postService.createPost(text, authorId);
        return "redirect:/post";
    }

    // 전체 조회
    @GetMapping
    public String postsList(Model model) {
        List<Posts> posts = postService.getPosts();
        model.addAttribute("posts", posts);
        return "post/list";
    }

    // 특정 회원의 게시글 조회
    @GetMapping("/author/{authorId}")
    public String postsByAuthor(@PathVariable Long authorId, Model model) {
        List<Posts> posts = postService.getPostsByAuthor(authorId);
        User author = userService.getUser(authorId);
        model.addAttribute("posts", posts);
        model.addAttribute("author", author);
        return "post/authorlist";
    }

    // 삭제
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/post";
    }

    // 수정 폼
    @GetMapping("/{id}/edit")
    public String editPostForm(@PathVariable Long id, Model model) {
        Posts post = postService.getPost(id);
        model.addAttribute("post", post);
        return "post/edit";
    }

    // 수정 처리
    @PostMapping("/{id}/update")
    public String updatePost(@PathVariable Long id,
                             @RequestParam("text") String text) {
        Posts post = new Posts();
        post.setId(id);
        post.setText(text);
        postService.updatePost(post);
        return "redirect:/post";
    }
}
