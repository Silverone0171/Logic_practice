package org.example.login_logic.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// 이 클래스는 DB 테이블이 됨
// DB 테이블이 되는 클래스
@Entity
public class Character {

    @Id // 기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // 이름
    private int level;   // 레벨
    private int hp;      // 체력
    private int attack;  // 공격력
    private int exp;     // 경험치
    private int gold;    // 골드
    private int maxHp;   // 최대체력
    private int maxExp;  //최대경험치
    private int sp;
    private int hpPotion;

    public Character() {}

    // getter & setter
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getHpPotion() { return  hpPotion; }
    public void setHpPotion(int hpPotion) { this.hpPotion = hpPotion; }

    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getSP() { return sp; }
    public void setSP(int sp) { this.sp = sp; }

    public int getAttack() { return attack; }
    public void setAttack(int attack) { this.attack = attack; }

    public int getMaxExp() {return maxExp;}
    public void setMaxExp(int maxExp) {this.maxExp = maxExp;}

    public int getExp() { return exp; }
    public void setExp(int exp) { this.exp = exp; }


    // 골드 조회
    public int getGold() {
        return gold;
    }

    // 골드 변경
    public void setGold(int gold) {
        this.gold = gold;
    }
    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }


}
