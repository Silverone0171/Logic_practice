package org.example.login_logic.domain;

import jakarta.persistence.*;

// 몬스터도 DB 테이블
@Entity
public class Monster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;      // 이름
    private int hp;           // 체력
    private int attack;       // 공격력
    private int expReward;    // 경험치 보상

    public Monster() {}

    // getter & setter
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getAttack() { return attack; }
    public void setAttack(int attack) { this.attack = attack; }

    public int getExpReward() { return expReward; }
    public void setExpReward(int expReward) { this.expReward = expReward; }
}