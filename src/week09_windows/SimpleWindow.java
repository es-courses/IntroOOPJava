package week09_windows;

import javax.swing.*;

public class SimpleWindow {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Window");
        frame.setSize(400,400);

        JButton button = new JButton("Click Me");
        frame.add(button);

        button.addActionListener(e -> {
            System.out.println("Button is clicked!");
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}
