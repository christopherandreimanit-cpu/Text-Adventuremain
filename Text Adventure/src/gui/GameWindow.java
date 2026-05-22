package gui;

import java.awt.*;
import javax.swing.*;

public class GameWindow {

    public JFrame window;

    
    public JLabel titleLabel;
    public JButton startButton;

    
    public JLabel hpLabel;
    public JLabel weaponLabel;
    public JLabel inventoryLabel;
    public JLabel monsterHpLabel;

    
    public JProgressBar playerHpBar;
    public JProgressBar monsterHpBar;

    
    public JLabel weaponIconLabel;

    
    public JTextArea textArea;

    
    public JButton choice1;
    public JButton choice2;
    public JButton choice3;
    public JButton choice4;

    public JButton inventoryButton;

    public GameWindow(ButtonHandler handler) {

        window = new JFrame();
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.getContentPane().setBackground(Color.BLACK);

        
        titleLabel = new JLabel("TEXT ADVENTURE");
        titleLabel.setBounds(160, 120, 500, 100);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 50));

        window.add(titleLabel);

        
        startButton = new JButton("START GAME");
        startButton.setBounds(300, 300, 200, 60);
        startButton.setBackground(Color.DARK_GRAY);
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);

        startButton.setActionCommand("start");
        startButton.addActionListener(handler);

        window.add(startButton);

        
        textArea = new JTextArea();
        textArea.setBounds(50, 40, 700, 150);
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(Color.WHITE);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Arial", Font.PLAIN, 18));
        textArea.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        window.add(textArea);

        
        hpLabel = new JLabel();
        hpLabel.setBounds(50, 210, 300, 30);
        hpLabel.setForeground(Color.WHITE);
        hpLabel.setFont(new Font("Arial", Font.BOLD, 18));

        window.add(hpLabel);

        playerHpBar = new JProgressBar(0, 30);
        playerHpBar.setBounds(50, 240, 250, 25);
        playerHpBar.setValue(30);
        playerHpBar.setStringPainted(true);
        playerHpBar.setForeground(Color.RED);

        window.add(playerHpBar);

        
        weaponLabel = new JLabel();
        weaponLabel.setBounds(50, 280, 300, 30);
        weaponLabel.setForeground(Color.WHITE);
        weaponLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        window.add(weaponLabel);

        
        weaponIconLabel = new JLabel();
        weaponIconLabel.setBounds(350, 210, 128, 128);

        window.add(weaponIconLabel);

        
        inventoryLabel = new JLabel();
        inventoryLabel.setBounds(50, 320, 700, 30);
        inventoryLabel.setForeground(Color.WHITE);
        inventoryLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        window.add(inventoryLabel);

        
        monsterHpLabel = new JLabel();
        monsterHpLabel.setBounds(50, 360, 300, 30);
        monsterHpLabel.setForeground(Color.WHITE);
        monsterHpLabel.setFont(new Font("Arial", Font.BOLD, 18));

        window.add(monsterHpLabel);

        monsterHpBar = new JProgressBar(0, 50);
        monsterHpBar.setBounds(50, 390, 250, 25);
        monsterHpBar.setValue(0);
        monsterHpBar.setStringPainted(true);
        monsterHpBar.setForeground(Color.GREEN);

        window.add(monsterHpBar);

        
        choice1 = new JButton();
        choice2 = new JButton();
        choice3 = new JButton();
        choice4 = new JButton();

        setupButton(choice1, 50, 450, handler);
        setupButton(choice2, 220, 450, handler);
        setupButton(choice3, 390, 450, handler);
        setupButton(choice4, 560, 450, handler);

        
        inventoryButton = new JButton("Inventory");
        inventoryButton.setBounds(50, 510, 150, 40);
        inventoryButton.setBackground(Color.DARK_GRAY);
        inventoryButton.setForeground(Color.WHITE);
        inventoryButton.setFocusPainted(false);

        inventoryButton.setActionCommand("inventory");
        inventoryButton.addActionListener(handler);

        window.add(inventoryButton);

        
        hideGameUI();

        window.setVisible(true);
    }

    private void setupButton(JButton b, int x, int y, ButtonHandler handler) {

        b.setBounds(x, y, 150, 40);
        b.setBackground(Color.DARK_GRAY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);

        b.setActionCommand("");
        b.addActionListener(handler);

        window.add(b);
    }

    
    public void showGameUI() {

        titleLabel.setVisible(false);
        startButton.setVisible(false);

        textArea.setVisible(true);

        hpLabel.setVisible(true);
        weaponLabel.setVisible(true);
        inventoryLabel.setVisible(true);
        monsterHpLabel.setVisible(true);

        playerHpBar.setVisible(true);
        monsterHpBar.setVisible(true);

        weaponIconLabel.setVisible(true);

        choice1.setVisible(true);
        choice2.setVisible(true);
        choice3.setVisible(true);
        choice4.setVisible(true);

        inventoryButton.setVisible(true);
    }

    
    public void hideGameUI() {

        textArea.setVisible(false);

        hpLabel.setVisible(false);
        weaponLabel.setVisible(false);
        inventoryLabel.setVisible(false);
        monsterHpLabel.setVisible(false);

        playerHpBar.setVisible(false);
        monsterHpBar.setVisible(false);

        weaponIconLabel.setVisible(false);

        choice1.setVisible(false);
        choice2.setVisible(false);
        choice3.setVisible(false);
        choice4.setVisible(false);

        inventoryButton.setVisible(false);
    }
}