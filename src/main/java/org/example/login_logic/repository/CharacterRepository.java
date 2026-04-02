package org.example.login_logic.repository;

import org.example.login_logic.domain.Character;
import org.springframework.data.jpa.repository.JpaRepository;

// DB와 연결해주는 인터페이스
public interface CharacterRepository extends JpaRepository<Character, Long> {
    // 기본 CRUD는 자동 생성됨 (save, findAll 등)
}