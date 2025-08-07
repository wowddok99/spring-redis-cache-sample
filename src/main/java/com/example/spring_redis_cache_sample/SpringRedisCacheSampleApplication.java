package com.example.spring_redis_cache_sample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class SpringRedisCacheSampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRedisCacheSampleApplication.class, args);
	}

}
