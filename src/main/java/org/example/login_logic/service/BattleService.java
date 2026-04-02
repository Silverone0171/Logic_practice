package org.example.login_logic.service;

import org.example.login_logic.domain.Character;
import org.example.login_logic.domain.Monster;
import org.springframework.stereotype.Service;

// 게임 로직 담당
@Service
public class BattleService {

    // 공격 로직
    public String attack(Character character, Monster monster) {

        // 캐릭터가 이미 죽어 있으면 전투 불가
        if (character.getHp() <= 0) {
            return "게임 오버! 캐릭터가 이미 사망했습니다.";
        }

        // 몬스터가 이미 죽어 있으면 공격 불가
        if (monster.getHp() <= 0) {
            return "몬스터가 이미 죽었습니다. 새 몬스터를 생성하세요.";
        }

        // 80% ~ 120% 사이의 랜덤 데미지 계산
        int damage = (int) (character.getAttack() * (0.8 + Math.random() * 0.4));

        // 20% 확률로 크리티컬 발생
        boolean critical = Math.random() < 0.2;

        // 크리티컬이면 데미지 1.2배
        if (critical) {
            damage *= 1.2;
        }

        // 캐릭터가 몬스터를 공격
        monster.setHp(monster.getHp() - damage);

        // 몬스터가 죽었을 때
        if (monster.getHp() <= 0) {

            // 경험치 획득
            character.setExp(character.getExp() + monster.getExpReward());
            // 골드 획득
            character.setGold(character.getGold() + 10);

            // 경험치가 맥스경험치 이상이면 레벨업
            if (character.getExp() >= character.getMaxExp()) {
                character.setExp(character.getExp() - character.getMaxExp());   // 경험치 초기화
                character.setLevel(character.getLevel() + 1);      // 레벨 증가
                character.setMaxExp(character.getMaxExp() + 50);
                character.setSP(character.getSP() + 3);
                character.setMaxHp(character.getMaxHp() + 50);
                character.setHp(character.getMaxHp());           // 체력 증가
                character.setAttack(character.getAttack() + 10);   // 공격력 증가
            }

            // 크리티컬 여부에 따라 메시지 다르게 반환
            if (critical) {
                return "💥 크리티컬! " + damage + " 데미지! 몬스터 처치!";
            }

            return damage + " 데미지! 몬스터 처치!";
        }

        // 몬스터 반격
        character.setHp(character.getHp() - monster.getAttack());

        // 캐릭터가 죽었는지 확인
        if (character.getHp() <= 0) {
            return "캐릭터 사망...";
        }

        // 전투 진행 중 메시지 반환
        if (critical) {
            return "💥 크리티컬! " + damage + " 데미지! 전투 진행 중";
        }

        return damage + " 데미지! 전투 진행 중";
    }
}