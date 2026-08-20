package com.football;

import javax.swing.*;
import java.awt.*;

public class Scoreboard {
    private Match match;
    private JFrame frame;
    private JLabel scoreLabel;
    private JLabel clockLabel;
    private JButton goalButtonA, goalButtonB, resetButton;
    private Timer timer;
    private int secondsElapsed;

    public Scoreboard(Match match) {
        this.match = match;
        initComponents();
    }

    private void initComponents() {
        frame = new JFrame("Football Scoreboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);

        ImageIcon icon = new ImageIcon(getClass().getResource("uefa-champions-league.png"));
        frame.setIconImage(icon.getImage());

        // Labels styled (black text now)
        clockLabel = new JLabel("Time: 00:00", SwingConstants.CENTER);
        clockLabel.setForeground(Color.BLACK);
        clockLabel.setFont(new Font("Arial", Font.BOLD, 16));

        scoreLabel = new JLabel(match.getScore(), SwingConstants.CENTER);
        scoreLabel.setForeground(Color.BLACK);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        goalButtonA = new JButton("Goal " + match.getTeamA().getName());
        goalButtonB = new JButton("Goal " + match.getTeamB().getName());
        resetButton = new JButton("Reset");

        goalButtonA.addActionListener(e -> {
            match.goalTeamA();
            scoreLabel.setText(match.getScore());
        });

        goalButtonB.addActionListener(e -> {
            match.goalTeamB();
            scoreLabel.setText(match.getScore());
        });

        resetButton.addActionListener(e -> {
            match.resetMatch();
            scoreLabel.setText(match.getScore());
            secondsElapsed = 0;
            clockLabel.setText("Time: 00:00");
        });

        // Background image scaled to frame size
        ImageIcon bgIcon = new ImageIcon(getClass().getResource("uefa.png"));
        Image scaledImage = bgIcon.getImage().getScaledInstance(frame.getWidth(), frame.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel background = new JLabel(scaledIcon);
        background.setLayout(new BorderLayout());

        // Top panel to hold clock and score stacked vertically
        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.setOpaque(false); // transparent so background shows
        topPanel.add(clockLabel);
        topPanel.add(scoreLabel);

        background.add(topPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(goalButtonA);
        buttonPanel.add(goalButtonB);
        buttonPanel.add(resetButton);

        background.add(buttonPanel, BorderLayout.SOUTH);

        // Set background as content pane
        frame.setContentPane(background);

        // Timer updates every second
        timer = new Timer(1000, e -> updateClock());
        timer.start();
        frame.setVisible(true);
    }
    private void updateClock() {
        secondsElapsed++;
        int gameMinutes = secondsElapsed * 3;

        if (Math.random() < 0.15) {
            if (Math.random() < 0.5) {
                match.goalTeamA();
                scoreLabel.setText(match.getScore() + "  (Goal " + match.getTeamA().getName() + " at " + gameMinutes + "’)");
            } else {
                match.goalTeamB();
                scoreLabel.setText(match.getScore() + "  (Goal " + match.getTeamB().getName() + " at " + gameMinutes + "’)");
            }
        }

        if (gameMinutes >= 90) {
            timer.stop();
            clockLabel.setText("Full Time");
        } else {
            clockLabel.setText(String.format("Time: %02d:%02d", gameMinutes, 0));
        }
    }
}
