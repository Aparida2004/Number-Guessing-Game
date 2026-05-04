import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class AdvancedNumberGuessingGame extends JFrame {

    private JTextField inputField;
    private JLabel resultLabel, attemptsLabel, timerLabel, scoreLabel;
    private JButton guessButton, restartButton;
    private JComboBox<String> difficultyBox;

    private int numberToGuess;
    private int attemptsLeft;
    private int score = 0;
    private int timeLeft;

    private Timer timer;

    public AdvancedNumberGuessingGame() {

        setTitle("Number Guessing Game");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // FULL SCREEN
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        // 🔠 Bigger Fonts
        Font titleFont = new Font("Segoe UI", Font.BOLD, 32);
        Font normalFont = new Font("Segoe UI", Font.PLAIN, 22);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 20);

        JLabel title = new JLabel("🎯 Guess the Number (1 - 100)");
        title.setFont(titleFont);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 🎮 Difficulty selector
        difficultyBox = new JComboBox<>(new String[]{"Easy", "Medium", "Hard"});
        difficultyBox.setFont(normalFont);
        difficultyBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        difficultyBox.setToolTipText("Select difficulty level");

        // 🔢 Input field
        inputField = new JTextField();
        inputField.setFont(normalFont);
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        inputField.setToolTipText("Enter your guess between 1 and 100");

        // 🔲 BIG Buttons
        guessButton = createBigButton("Guess", buttonFont);
        restartButton = createBigButton("Restart Game", buttonFont);
        restartButton.setEnabled(false);

        // 💬 Labels
        resultLabel = new JLabel("Start guessing!");
        resultLabel.setFont(normalFont);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        attemptsLabel = new JLabel("Attempts: ");
        attemptsLabel.setFont(normalFont);

        timerLabel = new JLabel("Time: ");
        timerLabel.setFont(normalFont);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(normalFont);

        // Add components
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));
        panel.add(difficultyBox);
        panel.add(Box.createVerticalStrut(20));
        panel.add(inputField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(guessButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(restartButton);
        panel.add(Box.createVerticalStrut(30));
        panel.add(resultLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(attemptsLabel);
        panel.add(timerLabel);
        panel.add(scoreLabel);

        add(panel);

        setupGame();

        guessButton.addActionListener(e -> checkGuess());
        restartButton.addActionListener(e -> setupGame());

        setVisible(true);
    }

    // 🔲 Big Animated Button
    private JButton createBigButton(String text, Font font) {
        JButton btn = new JButton(text);
        btn.setFont(font);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setToolTipText("Click to " + text.toLowerCase());

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(30, 144, 255));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(70, 130, 180));
            }

            public void mousePressed(MouseEvent e) {
                btn.setBackground(new Color(0, 102, 204));
            }
        });

        return btn;
    }

    private void setupGame() {
        Random rand = new Random();
        numberToGuess = rand.nextInt(100) + 1;

        String level = (String) difficultyBox.getSelectedItem();

        switch (level) {
            case "Easy":
                attemptsLeft = 10;
                timeLeft = 60;
                showMessage("Easy mode: Take your time!", Color.BLUE);
                break;
            case "Medium":
                attemptsLeft = 7;
                timeLeft = 40;
                showMessage("Medium mode: Stay sharp!", Color.ORANGE);
                break;
            case "Hard":
                attemptsLeft = 5;
                timeLeft = 25;
                showMessage("Hard mode: Good luck!", Color.RED);
                break;
        }

        inputField.setText("");
        guessButton.setEnabled(true);
        restartButton.setEnabled(false);

        updateLabels();
        startTimer();
    }

    private void startTimer() {
        if (timer != null) timer.stop();

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft + "s");

            if (timeLeft <= 0) {
                timer.stop();
                showMessage("⏱ Time's up! Number was: " + numberToGuess, Color.RED);
                endGame();
            }
        });

        timer.start();
    }

    private void checkGuess() {

        String text = inputField.getText();

        if (text.isEmpty()) {
            showMessage("⚠ Please enter a number!", Color.ORANGE);
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(text);
        } catch (Exception e) {
            showMessage("❌ Invalid input!", Color.RED);
            return;
        }

        attemptsLeft--;

        if (guess == numberToGuess) {
            showMessage("🎉 Correct! You win!", new Color(0, 153, 0));
            score += attemptsLeft * 10 + timeLeft;
            endGame();
        } else if (guess > numberToGuess) {
            showMessage("📉 Too High!", Color.RED);
        } else {
            showMessage("📈 Too Low!", Color.BLUE);
        }

        updateLabels();

        if (attemptsLeft == 0 && guess != numberToGuess) {
            showMessage("❌ Game Over! Number was: " + numberToGuess, Color.RED);
            endGame();
        }

        inputField.setText("");
    }

    // 💬 Interactive Messages
    private void showMessage(String msg, Color color) {
        resultLabel.setForeground(color);
        resultLabel.setText(msg);
    }

    private void updateLabels() {
        attemptsLabel.setText("Attempts: " + attemptsLeft);
        timerLabel.setText("Time: " + timeLeft + "s");
        scoreLabel.setText("Score: " + score);
    }

    private void endGame() {
        guessButton.setEnabled(false);
        restartButton.setEnabled(true);
        if (timer != null) timer.stop();
    }

    public static void main(String[] args) {
        new AdvancedNumberGuessingGame();
    }
}