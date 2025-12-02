package com.minimal_not_a_bot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.minimal_not_a_bot.model.BlogPost;

public interface BlogPostRepository extends JpaRepository<BlogPost, String> {
    Optional<BlogPost> findByPostHashCode(String postHashCode);
    // Optional<BlogPost> findByPostHashCode(String postHashCode);

}
