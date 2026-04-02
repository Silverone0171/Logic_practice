package org.example.login_logic.controller;

import org.example.login_logic.domain.Character;
import org.example.login_logic.repository.CharacterRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// API 담당
@RestController
@RequestMapping("/character")
public class HQ {


    private final CharacterRepository repository;
    // 생성자 주입 (Spring이 자동으로 넣어줌)
    public HQ(CharacterRepository repository) {
        this.repository = repository;
    }

    // 캐릭터 생성 API
    @PostMapping("/create")
    public Character create(@RequestBody Character character) {

        // DB에 저장
        return repository.save(character);
    }

    // 캐릭터 전체 조회
    @GetMapping("/list")
    public List<Character> list() {

        // DB에 있는 모든 캐릭터 가져오기
        return repository.findAll();
    }

    // 🔥 캐릭터 하나 조회 (여기에 추가)
    @GetMapping("/{id}")
    public Character getCharacter(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }
}