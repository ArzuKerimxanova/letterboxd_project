package org.example.letterboxd.repository;


import org.example.letterboxd.entity.History;
import org.example.letterboxd.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoryRepository extends JpaRepository<History, Long> {
    List<History> findByUsers(Users users);
}
