package org.example.login_logic.controller;

import org.example.login_logic.domain.Character;
import org.example.login_logic.repository.CharacterRepository;
import org.example.login_logic.service.ShopService;
import org.springframework.web.bind.annotation.*;

// 상점 API 담당
@RestController
@RequestMapping("/shop")
public class ShopController {

    // 캐릭터 DB 접근용
    private final CharacterRepository characterRepository;

    // 상점 로직용 서비스
    private final ShopService shopService;

    // 생성자 주입
    public ShopController(CharacterRepository characterRepository, ShopService shopService) {
        this.characterRepository = characterRepository;
        this.shopService = shopService;
    }

    // 체력 물약 구매 API
    @PostMapping("/buy/hp-potion")
    public String buyHpPotion(@RequestParam Long charId) {

        // 캐릭터 조회
        Character character = characterRepository.findById(charId)
                .orElseThrow(() -> new RuntimeException("캐릭터 없음"));

        // 물약 구매 로직 실행
        String result = shopService.buyHpPotion(character);

        // 변경된 캐릭터 상태 저장
        characterRepository.save(character);

        // 결과 반환
        return result;
    }
}