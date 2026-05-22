package game;

import javax.swing.*;

public class Weapon {

    public String name;
    public int damage;

    public ImageIcon icon;

    public Weapon(String name, int damage, String iconPath) {

        this.name = name;
        this.damage = damage;

        icon = new ImageIcon(iconPath);
    }
}