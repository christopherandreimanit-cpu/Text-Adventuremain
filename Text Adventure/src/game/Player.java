package game;

public class Player {

    public int hp;
    public int maxHp;

    public Weapon weapon;

    public Inventory inventory;

    public Player() {

        maxHp = 50;
        hp = maxHp;

        weapon = new Weapon(
                "Rusty Sword",
                5,
                "src/assets/rusty_sword.png"
        );

        inventory = new Inventory();

        inventory.addItem("Rusty Sword");
    }
}