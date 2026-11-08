package _02_jeopardy;


/*
 *    Copyright (c) The League of Amazing Programmers 2013-2019
 *    Level 1
 */


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import game_tools.Sound;


/* Check out the Jeopardy Handout to see what the end result should look like: http://bit.ly/1bvnvd4 */

public class Jeopardy implements ActionListener {
	private JButton firstButton;
	private JButton secondButton;
	private JButton thirdButton, fourthButton; 
	private JButton fifthButton;
	private JPanel quizPanel;
	private int score = 0;
	private JLabel scoreBox = new JLabel("0");
	private int buttonCount = 0;
	private Sound jeopardyThemeClip;



	public void run() {
		JFrame frame = new JFrame("Jeopardy");
		JPanel panel = new JPanel();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		quizPanel = new JPanel();
		frame.setLayout(new BorderLayout());
		panel = createHeader("Geographic History");
		
		quizPanel.add(panel);
		frame.add(quizPanel);
		// 1. Make the frame show up
		
		// 2. Give your frame a title

		// 3. Create a JPanel variable to hold the header using the createHeader method

		// 4. Add the header component to the quizPanel
		
		// 5. Add the quizPanel to the frame

		// 6. Use the createButton method to set the value of firstButton
		firstButton = createButton("$200");
		secondButton = createButton("$400");
		thirdButton = createButton("$600");
		fourthButton = createButton("$800");
		fifthButton = createButton("$1000");
		// 7. Add the firstButton to the quizPanel
		quizPanel.add(firstButton);
		// 8. Write the code to complete the createButton() method below. Check that your
		// game looks like Figure 1 in the Jeopardy Handout - http://bit.ly/1bvnvd4.

		// 9. Use the secondButton variable to hold a button using the createButton
		// method
		

		// 10. Add the secondButton to the quizPanel
		quizPanel.add(secondButton);
		quizPanel.add(thirdButton);
		quizPanel.add(fourthButton);
		quizPanel.add(fifthButton);
		// 11. Add action listeners to the buttons (2 lines of code)
		firstButton.addActionListener(this);
		secondButton.addActionListener(this);
		thirdButton.addActionListener(this);
		fourthButton.addActionListener(this);
		fifthButton.addActionListener(this);
		// 12. Write the code to complete the actionPerformed() method below

		// 13. Add buttons so that you have $200, $400, $600, $800 and $1000 questions
		
		 /*
		 * [optional] Use the showImage or playSound methods when the user answers a
		 * question
		 */
		
		frame.pack();
		quizPanel.setLayout(new GridLayout(buttonCount + 1, 3));
		frame.add(makeScorePanel(), BorderLayout.NORTH);
		frame.setSize(Toolkit.getDefaultToolkit().getScreenSize().height,
				Toolkit.getDefaultToolkit().getScreenSize().height);
		frame.setVisible(true);
	}


	private JButton createButton(String dollarAmount) {
		
		// Create a new JButton
		JButton wow = new JButton();
		// Set the text of the button to the dollarAmount
		wow.setText(dollarAmount);
		// Increment the buttonCount (this should make the layout vertical)
		buttonCount++;
		// Return your new button instead of the temporary button
		
		return wow;
	}

	@Override
    public void actionPerformed(ActionEvent e) {
		
		// Remove this temporary message after testing:
		JOptionPane.showMessageDialog(null, "pressed " + ((JButton) e.getSource()).getText() + " button");

		JButton buttonPressed = (JButton) e.getSource();
		// If the buttonPressed was the firstButton
		if(buttonPressed == firstButton) {
			askQuestion("whats the capital of france?", "paris", 200);
			firstButton.setVisible(false);
		}
		else if(buttonPressed == secondButton) {
			askQuestion("80 liechenstein soldiers were sent out on 1866, how many people came back?", "81", 400);
			secondButton.setVisible(false);
		}
		else if(buttonPressed == thirdButton) {
			askQuestion("Which country shares the longest continuous land border with another single country?", "Canada", 600);
			thirdButton.setVisible(false);
		}
		else if(buttonPressed == fourthButton) {
			askQuestion("What year was the Declaration of Independence signed?", "1776", 800);
			fourthButton.setVisible(false);
		}
		else {
			askQuestion("What was the world's first known written law code?", "Code of Hammurabi", 1000);
			fifthButton.setVisible(false);
		}
			// Call the askQuestion() method
		
			// Complete the code in the askQuestion() method. When you play the game, the score should change.
		
			// If the buttonPressed was the secondButton
		
			// Call the askQuestion() method with a harder question
		
			// Clear the text on the button that was pressed (set the button text to nothing)

	}

	private void askQuestion(String question, String correctAnswer, int prizeMoney) {
		
		// Use the playJeopardyTheme() method to play music while the use thinks of an answer
		playJeopardyTheme();
		// Remove this temporary message and replace it with a pop-up that asks the user the question
		// Stop the theme music when they have entered their response.
		String answer = JOptionPane.showInputDialog(question);
		// If the answer is correct
		stopJeopardyTheme();
		if(answer.equalsIgnoreCase(correctAnswer)) {
			score += prizeMoney;
			JOptionPane.showMessageDialog(null, "CORRECT!!!");
		}
			// Increase the score by the prizeMoney
		else {
			score -= prizeMoney;
			JOptionPane.showMessageDialog(null, "better luck next time buddy");
		}

			// Pop up a message to tell the user they were correct
		updateScore();
		// Otherwise

			// Decrement the score by the prizeMoney

			// Pop up a message to tell the user they were wrong and give them the correct answer

		// Call the updateScore() method

	}

	public void playJeopardyTheme() {
		String fileName = "_02_jeopardy/jeopardy.wav";
		jeopardyThemeClip = new Sound(fileName);
		jeopardyThemeClip.play();
	}

	public void stopJeopardyTheme() {
		jeopardyThemeClip.stop();
	}

	private Component makeScorePanel() {
		JPanel panel = new JPanel();
		panel.add(new JLabel("score:"));
		panel.add(scoreBox);
		panel.setBackground(Color.CYAN);
		return panel;
	}

	private void updateScore() {
		scoreBox.setText("" + score);
	}

	private JPanel createHeader(String topicName) {
		JPanel panelj = new JPanel();
		panelj.setLayout(new BoxLayout(panelj, BoxLayout.PAGE_AXIS));
		JLabel l1 = new JLabel(topicName);
		l1.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelj.add(l1);
		return panelj;
	}

	void showCorrectImage() {
		showImage("correct.jpg");
	}

	void showIncorrectImage() {
		showImage("incorrect.jpg");
	}

	private void showImage(String fileName) {
		JFrame frame = new JFrame();
		URL imageURL = getClass().getResource(fileName);
		Icon icon = new ImageIcon(imageURL);
		JLabel image = new JLabel(icon);
		frame.add(image);
		frame.setVisible(true);
		frame.pack();
	}
}
