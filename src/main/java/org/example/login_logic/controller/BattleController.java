package org.example.login_logic.controller;

import org.example.login_logic.domain.Character;
import org.example.login_logic.domain.Monster;
import org.example.login_logic.repository.CharacterRepository;
import org.example.login_logic.repository.MonsterRepository;
import org.example.login_logic.service.BattleService;
import org.springframework.web.bind.annotation.*;

// API 담당
@RestController
@RequestMapping("/battle")
public class BattleController {

    private final CharacterRepository characterRepository;
    private final MonsterRepository monsterRepository;
    private final BattleService battleService;

    // 생성자 (자동 주입)
    public BattleController(CharacterRepository characterRepository,
                            MonsterRepository monsterRepository,
                            BattleService battleService) {
        this.characterRepository = characterRepository;
        this.monsterRepository = monsterRepository;
        this.battleService = battleService;
    }

    // 공격 API
    @PostMapping("/attack")
    public String attack(@RequestParam Long charId, @RequestParam Long monsterId) {

        // 캐릭터 찾기
        Character character = characterRepository.findById(charId)
                .orElseThrow(() -> new RuntimeException("캐릭터 없음"));

        // 몬스터 찾기
        Monster monster = monsterRepository.findById(monsterId)
                .orElseThrow(() -> new RuntimeException("몬스터 없음"));

        // 전투 실행
        String result = battleService.attack(character, monster);

        // 캐릭터는 항상 상태 저장
        characterRepository.save(character);

        // 몬스터가 죽었는지 확인
        if (monster.getHp() <= 0) {

            // 죽은 몬스터는 삭제
            monsterRepository.delete(monster);

            // 새 몬스터 생성
            Monster newMonster = new Monster();
            newMonster.setName("고블린");
            newMonster.setHp(80);
            newMonster.setAttack(8);
            newMonster.setExpReward(30);


            // 새 몬스터 저장
            monsterRepository.save(newMonster);

            // 결과 메시지에 추가
            result += " 새로운 몬스터 [고블린] 이 나타났습니다!";
        } else {
            // 몬스터가 살아 있으면 현재 상태 저장
            monsterRepository.save(monster);
        }

        return result;
    }
}
