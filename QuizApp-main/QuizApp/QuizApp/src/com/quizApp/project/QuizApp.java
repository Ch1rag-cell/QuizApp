package com.quizApp.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

	String[] questions = {
		    "Which of these is not a Java keyword?",
		    "What is the default value of an int variable?",
		    "Which method is the entry point of a Java program?",
		    "Which of these is used to create an object in Java?",
		    "Which keyword is used to inherit a class in Java?",
		    "Which data type is used to store true or false?",
		    "Which of the following is a loop structure?",
		    "What is the size of float in Java?",
		    "Which symbol is used to access members of an object?",
		    "Which exception is thrown when dividing by zero?"
		};

		String[][] options = {
		    {"class", "int", "get", "new"},
		    {"0", "null", "undefined", "1"},
		    {"start()", "main()", "run()", "init()"},
		    {"new", "class", "import", "object"},
		    {"this", "super", "extends", "implements"},
		    {"boolean", "int", "char", "double"},
		    {"if", "for", "switch", "case"},
		    {"2 bytes", "4 bytes", "8 bytes", "16 bytes"},
		    {".", ",", "::", "->"},
		    {"ArithmeticException", "NullPointerException", "IOException", "IndexOutOfBoundsException"}
		};

		char[] correctAnswers = {'C', 'A', 'B', 'A', 'C', 'A', 'B', 'B', 'A', 'A'};

    int currentQuestion = 0;
    int score = 0;

    JLabel questionLabel;
    JRadioButton[] optionButtons;
    ButtonGroup buttonGroup;
    JButton nextButton;

    public QuizApp() {
        setTitle("Java Quiz App");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        questionLabel = new JLabel("Question here");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(4, 1));
        optionButtons = new JRadioButton[4];
        buttonGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            buttonGroup.add(optionButtons[i]);
            centerPanel.add(optionButtons[i]);
        }

        add(centerPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.addActionListener(this);
        add(nextButton, BorderLayout.SOUTH);

        loadQuestion();
        setVisible(true);
    }

    private void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionLabel.setText("Q" + (currentQuestion + 1) + ": " + questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[currentQuestion][i]);
                optionButtons[i].setSelected(false);
            }
        } else {
            showResult();
        }
    }

    private void showResult() {
        JOptionPane.showMessageDialog(this,
                "Quiz Over!\nYour Score: " + score + " out of " + questions.length,
                "Result", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selected = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selected = i;
                break;
            }
        }

        if (selected != -1) {
            char selectedChar = (char) ('A' + selected);
            if (selectedChar == correctAnswers[currentQuestion]) {
                score++;
            }
        }

        currentQuestion++;
        loadQuestion();
    }

    public static void main(String[] args) {
        new QuizApp();
    }


}