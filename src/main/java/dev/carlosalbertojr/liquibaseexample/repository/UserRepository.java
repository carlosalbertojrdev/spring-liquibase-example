package dev.carlosalbertojr.liquibaseexample.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.carlosalbertojr.liquibaseexample.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
