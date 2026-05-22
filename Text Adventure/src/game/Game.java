package game;

import gui.*;
import story.Story;

public class Game {

    public GameWindow window;
    public ButtonHandler handler;
    public Story story;

    public Player player;

    public Game() {

        
        player = new Player();

        
        handler = new ButtonHandler(this);

        
        window = new GameWindow(handler);

        
        story = new Story(this);
    }
}