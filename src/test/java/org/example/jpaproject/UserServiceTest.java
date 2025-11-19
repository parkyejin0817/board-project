package org.example.jpaproject;

import org.example.jpaproject.board.service.UserService;
import org.example.jpaproject.board.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void createUser() {
        User user = userService.createUser("박예진", "sk47304842@icloud.com");

        assertThat(user).isNotNull();
        assertThat(user.getId()).isNotNull();
        assertThat(user.getName()).isEqualTo("박예진");
        assertThat(user.getEmail()).isEqualTo("sk47304842@icloud.com");
    }

    @Test
    void getUser() {
        User createdUser = userService.createUser("박박박", "parkpark@gmail.com");

        User user = userService.getUser(createdUser.getId());

        assertThat(user).isNotNull();
        assertThat(user.getName()).isEqualTo("박박박");
    }

    @Test
    void getUserNotFound() {
        assertThatThrownBy(() -> userService.getUser(999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("찾을 수 없습니다");
    }

    @Test
    void getUsers() {
        userService.createUser("박예진", "sk47304842@icloud.com");
        userService.createUser("박박박", "parkpark@gmail.com");

        List<User> users = userService.getUsers();

        assertThat(users).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void getUserByEmail() {
        userService.createUser("박예진", "sk47304842@icloud.com");

        User user = userService.getUserByEmail("sk47304842@icloud.com");

        assertThat(user).isNotNull();
        assertThat(user.getName()).isEqualTo("박예진");
    }

    @Test
    void getUserByEmailNotFound() {
        assertThatThrownBy(() -> userService.getUserByEmail("notfound@exmple.com"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void updateUser() {
        User createdUser = userService.createUser("박예진", "sk47304842@icloud.com");

        User user = new User();
        user.setId(createdUser.getId());
        user.setName("바계진");
        user.setEmail("abz338790@gmail.com");

        User updatedUser = userService.updateUser(user);

        assertThat(updatedUser.getName()).isEqualTo("바계진");
        assertThat(updatedUser.getEmail()).isEqualTo("abz338790@gmail.com");
    }

    @Test
    void deleteUser() {
        User createdUser = userService.createUser("박예진", "sk47304842@icloud.com");

        userService.deleteUser(createdUser.getId());

        assertThatThrownBy(() -> userService.getUser(createdUser.getId()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
