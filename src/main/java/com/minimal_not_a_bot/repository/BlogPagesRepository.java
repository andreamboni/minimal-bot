package com.minimal_not_a_bot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.minimal_not_a_bot.model.BlogPages;

@Repository
public interface BlogPagesRepository extends JpaRepository<BlogPages, String>{
}
