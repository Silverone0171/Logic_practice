package org.example.login_logic.controller;

import org.example.login_logic.domain.Monster;
import org.example.login_logic.repository.MonsterRepository;
import org.springframework.web.bind.annotation.*;

// 몬스터 API
@RestController
@RequestMapping("/monster")
public class MonsterController {

    private final MonsterRepository repository;

    public MonsterController(MonsterRepository repository) {
        this.repository = repository;
    }

    // 몬스터 생성
    @PostMapping("/create")
    public Monster create(@RequestBody Monster monster) {
        return repository.save(monster);
    }

    // 몬스터 전체 조회
    @GetMapping("/list")
    public Object list() {
        return repository.findAll();
    }
    // 몬스터 1마리 조회 API
// 예: /monster/1
    @GetMapping("/{id}")
    public Monster getMonster(@PathVariable Long id) {
        // id에 해당하는 몬스터를 DB에서 찾음
        // 없으면 에러 발생
        return repository.findById(id).orElseThrow();
    }

}