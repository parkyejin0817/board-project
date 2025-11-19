package org.example.jpaproject.board.repository;

import org.example.jpaproject.board.domain.Posts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Posts, Long> {
    List<Posts> findByAuthorId(Long authorId);
}
