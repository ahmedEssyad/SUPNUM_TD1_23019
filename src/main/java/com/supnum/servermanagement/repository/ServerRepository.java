package com.supnum.servermanagement.repository;

import com.supnum.servermanagement.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    
    Optional<Server> findByName(String name);
    
    boolean existsByName(String name);
}
