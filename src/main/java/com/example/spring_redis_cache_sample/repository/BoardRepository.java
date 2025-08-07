package com.example.spring_redis_cache_sample.repository;

import com.example.spring_redis_cache_sample.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board, Long> {}
