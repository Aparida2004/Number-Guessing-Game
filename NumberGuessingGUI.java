import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGUI extends JFrame implements ActionListener {

    private JTextField inputField;
    private JLabel resultLabel, attemptsLabel;
    private JButton guessButton, restartButton;

    private int numberToGuess;
    private int attemptsLeft = 7;

    public NumberGuessingGUI() {
        setTitle("Number Guessing Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Components
        JLabel title = new JLabel("Guess a number (1-100)");
        title.setFont(new Font("Arial", Font.BOLD, 16));

        inputField = new JTextField(10);

        guessButton = new JButton("Guess");
        restartButton = new JButton("Restart");
        restartButton.setEnabled(false);

        resultLabel = new JLabel(" ");
        attemptsLabel = new JLabel("Attempts left: 7");

        // Add components
        add(title);
        add(inputField);
        add(guessButton);
        add(restartButton);
        add(resultLabel);
        add(attemptsLabel);

        // Actions
        guessButton.addActionListener(this);
        restartButton.addActionListener(this);

        generateNumber();

        setVisible(true);
    }

    private void generateNumber() {
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {
            handleGuess();
        } else if (e.getSource() == restartButton) {
            restartGame();
        }
    }

    private void handleGuess() {
        String text = inputField.getText();

        if (text.isEmpty()) {
            resultLabel.setText("Enter a number!");
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid input!");
            return;
        }

        attemptsLeft--;

        if (guess == numberToGuess) {
            resultLabel.setText("🎉 Correct! You win!");
            endGame();
        } else if (guess > numberToGuess) {
            resultLabel.setText("Too High!");
        } else {
            resultLabel.setText("Too Low!");
        }

        attemptsLabel.setText("Attempts left: " + attemptsLeft);

        if (attemptsLeft == 0 && guess != numberToGuess) {
            resultLabel.setText("Game Over! Number was: " + numberToGuess);
            endGame();
        }

        inputField.setText("");
    }

    private void endGame() {
        guessButton.setEnabled(false);
        restartButton.setEnabled(true);
    }

    private void restartGame() {
        attemptsLeft = 7;
        generateNumber();

        attemptsLabel.setText("Attempts left: " + attemptsLeft);
        resultLabel.setText(" ");

        guessButton.setEnabled(true);
        restartButton.setEnabled(false);
    }

    public static void main(String[] args) {
        new NumberGuessingGUI();
    }
}