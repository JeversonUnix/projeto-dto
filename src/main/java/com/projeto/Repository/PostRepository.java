package com.projeto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projeto.Model.Post;


@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
}
