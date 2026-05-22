package story;

import game.*;
import gui.InventoryWindow;

public class Story {

    Game game;
    Enemy enemy;

    boolean gameOver = false;
    String lastScene = "hallway";

    
    boolean goblinDefeated = false;
    boolean wolfDefeated = false;
    boolean dragonDefeated = false;

    public Story(Game game) {
        this.game = game;
    }

    
    private void resetButtons() {

        game.window.choice1.setText("");
        game.window.choice2.setText("");
        game.window.choice3.setText("");
        game.window.choice4.setText("");

        game.window.choice1.setActionCommand("");
        game.window.choice2.setActionCommand("");
        game.window.choice3.setActionCommand("");
        game.window.choice4.setActionCommand("");
    }

    
    private void winGame() {

        enemy = null;
        gameOver = true;

        resetButtons();

        game.window.textArea.setText(
                "YOU HAVE DEFEATED THE DRAGON KING!\n\n" +
                "THE KINGDOM IS SAVED.\n" +
                "=== YOU WIN ==="
        );

        game.window.choice1.setText("Restart");
        game.window.choice1.setActionCommand("restart");

        updateUI();
    }

    
    public void startGame() {

        gameOver = false;

        goblinDefeated = false;
        wolfDefeated = false;
        dragonDefeated = false;

        game.player.maxHp = 50;
        game.player.hp = game.player.maxHp;

        // STARTER WEAPON
        game.player.weapon = new Weapon(
                "Rusty Sword",
                5,
                "src/assets/rusty_sword.png"
        );

        game.player.inventory.clear();
        game.player.inventory.addItem("Rusty Sword");

        enemy = null;

        resetButtons();
        updateUI();

        game.window.textArea.setText(
                "You wake up in a dark dungeon...\n\n" +
                "You only have a Rusty Sword."
        );

        game.window.choice1.setText("Hallway");
        game.window.choice1.setActionCommand("hallway");

        game.window.choice2.setText("Sleep");
        game.window.choice2.setActionCommand("sleep");
    }

    
    public void showInventory() {

        enemy = null;

        new InventoryWindow(game.player.inventory.getItems());

        resetButtons();

        game.window.textArea.setText("Inventory opened.");

        game.window.choice1.setText("Back");
        game.window.choice1.setActionCommand(lastScene);

        updateUI();
    }

    
    public void hallway() {

        enemy = null;
        lastScene = "hallway";

        resetButtons();
        updateUI();

        game.window.textArea.setText("You are in a stone hallway.");

        game.window.choice1.setText("Chest");
        game.window.choice1.setActionCommand("chest");

        game.window.choice2.setText("Goblin");
        game.window.choice2.setActionCommand("goblin");

        game.window.choice3.setText("Forest");
        game.window.choice3.setActionCommand("forest");

        game.window.choice4.setText("Restart");
        game.window.choice4.setActionCommand("restart");
    }

    
    public void chestRoom() {

        enemy = null;

        resetButtons();

        // WEAPON UPGRADE
        game.player.weapon = new Weapon(
                "Steel Sword",
                10,
                "src/assets/steel_sword.png"
        );

        game.player.inventory.addItem("Steel Sword");

        updateUI();

        game.window.textArea.setText(
                "Inside the chest...\n\n" +
                "You found a Steel Sword!\n" +
                "Your attack power increased!"
        );

        game.window.choice1.setText("Continue");
        game.window.choice1.setActionCommand("continue");
    }

    
    public void goblinRoom() {

        lastScene = "goblin";

        resetButtons();
        updateUI();

        if (goblinDefeated) {

            game.window.textArea.setText("The goblin corpse lies here.");

            game.window.choice1.setText("Continue");
            game.window.choice1.setActionCommand("continue");

            game.window.choice2.setText("Hallway");
            game.window.choice2.setActionCommand("hallway");

            return;
        }

        enemy = new Enemy("Goblin", 20, 4);

        updateUI();

        game.window.textArea.setText("A Goblin appears!");

        battleMenu();
    }

    
    public void forest() {

        enemy = null;
        lastScene = "forest";

        resetButtons();
        updateUI();

        game.window.textArea.setText("You enter a forest.");

        game.window.choice1.setText("Wolf");
        game.window.choice1.setActionCommand("wolf");

        game.window.choice2.setText("Potion");
        game.window.choice2.setActionCommand("potion");

        game.window.choice3.setText("Castle");
        game.window.choice3.setActionCommand("castle");
    }

    
    public void wolfBattle() {

        lastScene = "forest";

        resetButtons();
        updateUI();

        if (wolfDefeated) {

            game.window.textArea.setText("The wolf is already dead.");

            game.window.choice1.setText("Continue");
            game.window.choice1.setActionCommand("continue");
            return;
        }

        enemy = new Enemy("Wolf", 25, 5);

        updateUI();

        game.window.textArea.setText("A wild Wolf appears!");

        battleMenu();
    }

    
    public void castleGate() {

        enemy = null;
        lastScene = "castle";

        resetButtons();
        updateUI();

        game.window.textArea.setText("You stand before a castle gate.");

        game.window.choice1.setText("Dragon");
        game.window.choice1.setActionCommand("dragon");

        game.window.choice2.setText("Potion");
        game.window.choice2.setActionCommand("potion");

        game.window.choice3.setText("Forest");
        game.window.choice3.setActionCommand("forest");
    }

    
    public void dragonBattle() {

        lastScene = "castle";

        resetButtons();
        updateUI();

        if (dragonDefeated) {

            game.window.textArea.setText("The Dragon King is already slain.");

            game.window.choice1.setText("Restart");
            game.window.choice1.setActionCommand("restart");
            return;
        }

        enemy = new Enemy("Dragon King", 50, 10);

        updateUI();

        game.window.textArea.setText("THE DRAGON AWAKENS!");

        battleMenu();
    }

    
    public void potion() {

        game.player.hp += 10;

        if(game.player.hp > game.player.maxHp) {
            game.player.hp = game.player.maxHp;
        }

        game.player.inventory.addItem("Potion");

        resetButtons();
        updateUI();

        game.window.textArea.setText("You healed +10 HP.");

        game.window.choice1.setText("Continue");
        game.window.choice1.setActionCommand("continue");
    }

    
    public void battleMenu() {

        resetButtons();

        game.window.choice1.setText("Attack");
        game.window.choice1.setActionCommand("attack");

        game.window.choice2.setText("Run");
        game.window.choice2.setActionCommand("run");
    }

    
    public void attackEnemy() {

        enemy.hp -= game.player.weapon.damage;

        if(enemy.hp < 0) {
            enemy.hp = 0;
        }

        if (enemy.hp > 0) {

            game.player.hp -= enemy.damage;

            if(game.player.hp < 0) {
                game.player.hp = 0;
            }
        }

        updateUI();

        if (game.player.hp <= 0) {

            enemy = null;
            gameOver = true;

            resetButtons();

            game.window.textArea.setText(
                    "YOU DIED...\n\n" +
                    "The enemy defeated you."
            );

            game.window.choice1.setText("Restart");
            game.window.choice1.setActionCommand("restart");

            return;
        }

        if (enemy.hp <= 0) {

            if (enemy.name.equals("Goblin")) goblinDefeated = true;
            if (enemy.name.equals("Wolf")) wolfDefeated = true;

            if (enemy.name.equals("Dragon King")) {

                dragonDefeated = true;
                winGame();
                return;
            }

            enemy = null;

            resetButtons();

            game.window.textArea.setText(
                    "Enemy defeated!\n\n" +
                    "You survived the battle."
            );

            game.window.choice1.setText("Continue");
            game.window.choice1.setActionCommand("continue");

            game.window.choice2.setText("Potion");
            game.window.choice2.setActionCommand("potion");

            game.window.choice3.setText("Hallway");
            game.window.choice3.setActionCommand("hallway");

            updateUI();
        }
    }

    
    public void continueForward() {

        switch (lastScene) {

            case "goblin":
                forest();
                break;

            case "forest":
                castleGate();
                break;

            case "castle":
                dragonBattle();
                break;

            default:
                hallway();
                break;
        }
    }

    
    public void run() {

        enemy = null;

        game.window.textArea.setText(
                "You escaped safely."
        );

        hallway();
    }

    
    public void sleep() {

        gameOver = true;

        resetButtons();

        game.window.textArea.setText(
                "You went back to sleep...\n\n" +
                "Game Over."
        );

        game.window.choice1.setText("Restart");
        game.window.choice1.setActionCommand("restart");
    }

    
    public void restart() {
        startGame();
    }

    
    public void updateUI() {

        
        game.window.hpLabel.setText(
                "HP: " +
                game.player.hp +
                "/" +
                game.player.maxHp
        );

        
        game.window.playerHpBar.setMaximum(
                game.player.maxHp
        );

        game.window.playerHpBar.setValue(
                game.player.hp
        );

        
        game.window.weaponLabel.setText(
                "Weapon: " +
                game.player.weapon.name
        );

        
        game.window.weaponIconLabel.setIcon(
                game.player.weapon.icon
        );

        
        game.window.inventoryLabel.setText(
                "Inventory: " +
                game.player.inventory.getItems()
        );

        
        if (enemy != null) {

            game.window.monsterHpLabel.setText(
                    enemy.name +
                    " HP: " +
                    enemy.hp
            );

            game.window.monsterHpBar.setMaximum(50);
            game.window.monsterHpBar.setValue(enemy.hp);

        } else {

            game.window.monsterHpLabel.setText(
                    "Monster HP: None"
            );

            game.window.monsterHpBar.setValue(0);
        }
    }
}