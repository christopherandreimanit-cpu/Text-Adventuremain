package combat;

import game.Enemy;
import game.Game;

public class BattleSystem {

    Game game;

    public BattleSystem(Game game) {

        this.game = game;
    }

    public void attack(Enemy enemy) {

        enemy.hp -= game.player.weapon.damage;

        if(enemy.hp < 0) {
            enemy.hp = 0;
        }

        game.window.monsterHpBar.setValue(enemy.hp);

        game.window.textArea.setText(
                "You attacked with " +
                game.player.weapon.name +
                "!\n\nEnemy took " +
                game.player.weapon.damage +
                " damage!"
        );

        if(enemy.hp > 0) {

            game.player.hp -= enemy.damage;

            if(game.player.hp < 0) {
                game.player.hp = 0;
            }

            game.window.playerHpBar.setValue(
                    game.player.hp
            );

            game.window.textArea.append(
                    "\n\nEnemy attacked back for " +
                    enemy.damage +
                    " damage!"
            );

        } else {

            game.window.textArea.setText(
                    "Enemy defeated!"
            );
        }
    }
}