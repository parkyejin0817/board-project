package org.example.jpaproject;

import org.example.jpaproject.board.service.PostService;
import org.example.jpaproject.board.service.UserService;
import org.example.jpaproject.board.domain.Posts;
import org.example.jpaproject.board.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class PostServiceTest {

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @Test
    void createPost() {
        User user = userService.createUser("박예진", "sk47304842@icloud.com");

        Posts post = postService.createPost("낙곱새 먹고싶다", user.getId());

        assertThat(post).isNotNull();
        assertThat(post.getId()).isNotNull();
        assertThat(post.getText()).isEqualTo("낙곱새 먹고싶다");
        assertThat(post.getAuthor().getName()).isEqualTo("박예진");
    }

    @Test
    void getPosts() {
        User user = userService.createUser("박예진", "sk47304842@icloud.com");
        postService.createPost("첫 번째 글", user.getId());
        postService.createPost("두 번째 글", user.getId());

        List<Posts> posts = postService.getPosts();

        assertThat(posts).hasSizeGreaterThanOrEqualTo(2);

    }


    @Test
    void getPostsByAuthor() {
        User user1 = userService.createUser("박예진", "sk47304842@icloud.com");
        User user2 = userService.createUser("박박박", "parkpark@gmail.com");

        postService.createPost("박예진 글1", user1.getId());
        postService.createPost("박예진 글2", user1.getId());
        postService.createPost("박박박 글", user2.getId());

        List<Posts> posts = postService.getPostsByAuthor(user1.getId());

        assertThat(posts).hasSize(2);
        assertThat(posts).allMatch(post -> post.getAuthor().getId().equals(user1.getId()));
    }

    @Test
    void updatePost() {
        User user = userService.createUser("박예진", "sk47304842@icloud.com");
        Posts createdPost = postService.createPost("원래 내용", user.getId());

        Posts post = new Posts();
        post.setId(createdPost.getId());
        post.setText("수정된 내용");

        Posts updatedPost = postService.updatePost(post);

        assertThat(updatedPost.getText()).isEqualTo("수정된 내용");
    }

    @Test
    void deletePost() {
        User user = userService.createUser("박예진", "sk47304842@icloud.com");
        Posts createdPost = postService.createPost("삭제할 글", user.getId());

        postService.deletePost(createdPost.getId());

        assertThatThrownBy(() -> postService.getPost(createdPost.getId()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void cascadeDeleteTest() {
        // User 삭제 시 Post도 함께 삭제되는지 테스트
        User user = userService.createUser("박예진", "sk47304842@icloud.com");
        Posts post = postService.createPost("고아 버리기 test", user.getId());

        user.getPosts().add(post);
        userService.deleteUser(user.getId());

        // User가 삭제되면 cascade로 Post도 삭제됨
        assertThatThrownBy(() -> postService.getPost(post.getId()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}