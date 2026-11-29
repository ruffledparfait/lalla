package _06_calculator;

import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculator {
	//misc
	JFrame frame = new JFrame("Simple Calculator");
	JPanel panel = new JPanel();
	
	//buttons
	JButton add = new JButton("add");
	JButton sub = new JButton("sub");
	JButton mul = new JButton("mul");
	JButton div = new JButton("div");
	//whatever these are
	JTextField o = new JTextField(); //1
	JTextField p = new JTextField(); //2
	public void run() {
		Dimension ob = new Dimension(400, 250);
		Dimension q = new Dimension(150, 25);
		Dimension u = new Dimension();
		o.setPreferredSize(q);
		p.setPreferredSize(q);
		panel.setPreferredSize(ob);
		frame.add(panel);
		panel.add(o);
		panel.add(p);
		frame.setVisible(true);
		frame.pack();
	}
	
	int add(int i, int e) {
		return i += e;
	}
	
	int divide(int i, int e) {
		return i/e;
	}
	
	int subtract(int i, int e) {
		return i-=e;
	}
	
	int multiple(int i, int e) {
		return i*e;
	}
	
}