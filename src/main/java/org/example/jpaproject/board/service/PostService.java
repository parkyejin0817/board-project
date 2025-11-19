package org.example.jpaproject.board.service;

import org.example.jpaproject.board.domain.Posts;
import org.example.jpaproject.board.domain.User;
import org.example.jpaproject.board.repository.PostRepository;
import org.example.jpaproject.board.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor

public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    // 게시글 생성
    @Transactional
    public Posts createPost(String text, Long authorId) {
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("작성자를 찾을 수 없습니다."));

        Posts post = new Posts(text, author);
        return postRepository.save(post);
    }

    // 게시글 조회 (ID)
    public Posts getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(id + "에 해당하는 게시글을 찾을 수 없습니다."));
    }

    // 전체 게시글 조회
    public List<Posts> getPosts() {
        return postRepository.findAll();
    }

    // 특정 회원의 게시글 조회
    public List<Posts> getPostsByAuthor(Long authorId) {
        return postRepository.findByAuthorId(authorId);
    }

    // 게시글 수정
    @Transactional
    public Posts updatePost(Posts post) {
        Posts updatePost = postRepository.findById(post.getId())
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다."));
        updatePost.setText(post.getText());
        return updatePost;
    }

    // 게시글 삭제
    @Transactional
    public void deletePost(Long id) {
        Posts post = getPost(id);
        postRepository.delete(post);
    }
}