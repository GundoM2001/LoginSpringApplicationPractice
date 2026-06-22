package co.za.gundom.spring_auth_demo.repository;

import co.za.gundom.spring_auth_demo.models.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
}
