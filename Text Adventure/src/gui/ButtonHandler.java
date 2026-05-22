package gui;

import game.Game;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonHandler implements ActionListener {

    Game game;

    public ButtonHandler(Game game) {
        this.game = game;
    }

    public void actionPerformed(ActionEvent e) {

        String c = e.getActionCommand();

        switch (c) {

            
            case "start":
                game.window.showGameUI();
                game.story.startGame();
                break;

            
            case "hallway":
                game.story.hallway();
                break;

            case "chest":
                game.story.chestRoom();
                break;

            case "goblin":
                game.story.goblinRoom();
                break;

            case "forest":
                game.story.forest();
                break;

            case "wolf":
                game.story.wolfBattle();
                break;

            case "castle":
                game.story.castleGate();
                break;

            case "dragon":
                game.story.dragonBattle();
                break;

            
            case "attack":
                game.story.attackEnemy();
                break;

            case "run":
                game.story.run();
                break;

            
            case "potion":
                game.story.potion();
                break;

            
            case "sleep":
                game.story.sleep();
                break;

            case "restart":
                game.story.restart();
                break;

            case "continue":
                game.story.continueForward();
                break;

            case "inventory":
                game.story.showInventory();
                break;
        }
    }
}