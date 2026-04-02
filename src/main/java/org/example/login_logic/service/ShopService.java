package org.example.login_logic.service;

import org.example.login_logic.domain.Character;
import org.springframework.stereotype.Service;

// 상점 로직 담당
@Service
public class ShopService {

    // 체력 물약 가격
    private static final int POTION_PRICE = 30;

    // 체력 물약 회복량
    private static final int POTION_HEAL_AMOUNT = 50;

    // 체력 물약 구매 로직
    public String buyHpPotion(Character character) {

        // 골드가 부족하면 구매 불가
        if (character.getGold() < POTION_PRICE) {
            return "골드가 부족합니다.";
        }

        // 물약 가격만큼 골드 차감
        character.setGold(character.getGold() - POTION_PRICE);

        // 물약 한개 얻음
        character.setHpPotion(character.getHpPotion() + 1 );

        // 구매 성공 메시지 반환
        return "체력 물약 +1";
    }
}