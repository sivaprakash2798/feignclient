package com.feignclient.provider.repository;

import com.feignclient.provider.dto.UserDTO;
import com.feignclient.provider.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmailOrPhone(String email, String phone);

    Optional<User> findByIdAndIsActiveTrue(Long id);

    List<User> findByIsActiveTrue();
}
