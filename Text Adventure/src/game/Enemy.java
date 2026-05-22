package game;

public class Enemy {

    public String name;
    public int hp;
    public int maxHp;
    public int damage;

    public Enemy(String name, int hp, int damage) {

        this.name = name;

        this.hp = hp;
        this.maxHp = hp;

        this.damage = damage;
    }
}