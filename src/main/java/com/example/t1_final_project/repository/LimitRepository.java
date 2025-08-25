package com.example.t1_final_project.repository;

import com.example.t1_final_project.entity.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LimitRepository extends JpaRepository<Limit, Long> {
    Optional<Limit> findByClientId(Long clientId);

    @Modifying
    @Query(value = """
            UPDATE limits SET balance = 10000
            """,
            nativeQuery = true)
    void resetBalance();
}
