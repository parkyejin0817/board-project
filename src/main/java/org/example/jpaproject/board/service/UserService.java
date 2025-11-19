package org.example.jpaproject.board.service;

import org.example.jpaproject.board.domain.User;
import org.example.jpaproject.board.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 회원 생성
    @Transactional
    public User createUser(String name, String email) {
        User user = new User(name, email);
        return userRepository.save(user);
    }

    // 회원 조회 (ID)
    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(id + "에 해당하는 회원을 찾을 수 없습니다."));
    }

    // 전체 회원 조회
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    // 회원 조회 (Email)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException(email + "을 사용하는 회원이 없습니다."));
    }

    // 회원 수정
    @Transactional
    public User updateUser(User user) {
        User updateUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("해당 회원이 존재하지 않습니다."));
        updateUser.setName(user.getName());
        updateUser.setEmail(user.getEmail());
        return updateUser;
    }

    // 회원 삭제 (cascade로 Post도 함께 삭제됨)
    @Transactional
    public void deleteUser(Long id) {
        User user = getUser(id);
        userRepository.delete(user);
    }
}
