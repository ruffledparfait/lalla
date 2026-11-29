package _05_fortune_teller;
/*
 *    Copyright (c) The League of Amazing Programmers 2013-2019
 *    Level 1
 */


import java.util.Random;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Magic8Ball {

	// 1. Make a main method that includes all the steps below….
	public static void main(String[] args) throws Exception {

    
	// 2. Make a variable that will hold a random number and put a random number into this variable using new 
		int e = new Random().nextInt(4);
		   
	
		System.out.println(e);
	
		String i = JOptionPane.showInputDialog("Ask the wonders you seek the answers for, for I will answer in simple yes or noes you mortals speak in.");
	
		if(e == 0) {
			JOptionPane.showMessageDialog(null, "Undoubtedly.");
		}
		else if(e == 1) {
			JOptionPane.showMessageDialog(null, "Perhaps not.");
		}
		else if(e == 2) {
			JOptionPane.showMessageDialog(null, "I lack the wisdom of this topic, it is not mine to spare the answer of.");
		}
		else if(i.equalsIgnoreCase("can i ever afford a house")) {
			JOptionPane.showMessageDialog(null, "NO!!!!!!!!!!");
		}
		else {
			JOptionPane.showMessageDialog(null, "these greedful answers are probithed to you dont bother asking again");
		}
	// -- tell the user "Yes"

	// 6. If the random number is 1

	// -- tell the user "No"

	// 7. If the random number is 2

	// -- tell the user "Maybe you should ask Google?"

	// 8. If the random number is 3

	// -- write your own answer

}
}
