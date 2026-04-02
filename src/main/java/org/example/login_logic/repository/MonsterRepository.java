package org.example.login_logic.repository;

import org.example.login_logic.domain.Monster;
import org.springframework.data.jpa.repository.JpaRepository;

// 몬스터 DB 접근
public interface MonsterRepository extends JpaRepository<Monster, Long> {
}