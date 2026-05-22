package gui;

import java.awt.*;
import javax.swing.*;

public class InventoryWindow extends JFrame {

    public InventoryWindow(String items) {

        setTitle("Inventory");
        setSize(320, 420);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);

        JTextArea text = new JTextArea();
        text.setBounds(20, 20, 260, 280);
        text.setBackground(Color.BLACK);
        text.setForeground(Color.WHITE);
        text.setEditable(false);
        text.setText(items);

        add(text);

        JButton close = new JButton("Close");
        close.setBounds(100, 320, 100, 40); 
        close.setBackground(Color.DARK_GRAY);
        close.setForeground(Color.WHITE);

        close.addActionListener(e -> dispose());

        add(close);

        setVisible(true);
    }
}