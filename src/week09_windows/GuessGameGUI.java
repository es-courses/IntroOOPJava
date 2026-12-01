package week09_windows;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GuessGameGUI {
    private JFrame frame;
    private JButton guessBtn;
    private JTextField guessField;
    private JLabel feedbackLabel;
    private int secret;

    public GuessGameGUI() {
        Random rand = new Random();
        secret = rand.nextInt(100);
        frame = new JFrame("Guess Game");
        frame.setSize(400, 400);
        frame.add(createNorthPanel(), BorderLayout.NORTH);
        frame.add(createCenterPanel(), BorderLayout.CENTER);
        frame.add(createSouthPanel(), BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public JPanel createNorthPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Guess: "));
        guessField = new JTextField(10);
        panel.add(guessField);
        return panel;
    }

    public JPanel createCenterPanel() {
        JPanel panel = new JPanel();
        guessBtn = new JButton("Guess");
        panel.add(guessBtn);
        guessBtn.addActionListener(e -> {
            String guess = guessField.getText();
            int guessValue = Integer.parseInt(guess);
            if (secret == guessValue) {
                feedbackLabel.setText("FOUND!");
            }
            else if(secret > guessValue) {
                feedbackLabel.setText("Go Up!");
            }
            else  {
                feedbackLabel.setText("Go Down!");
            }
        });
        return  panel;
    }

    public JPanel createSouthPanel() {
        JPanel panel = new JPanel();
        feedbackLabel = new JLabel("No guesses yet");
        panel.add(feedbackLabel);
        return panel;
    }

    public static void main() {
        GuessGameGUI gui = new GuessGameGUI();
    }

}
