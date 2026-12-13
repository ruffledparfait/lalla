package _06_calculator;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculator implements ActionListener {
	//misc
	JFrame frame = new JFrame("Simple Calculator");
	JPanel panel = new JPanel();
	JLabel label = new JLabel();
	
	//buttons
	JButton add = new JButton("add");
	JButton sub = new JButton("sub");
	JButton mul = new JButton("mul");
	JButton div = new JButton("div");
	
	//whatever these are
	JTextField o = new JTextField(); //1
	JTextField p = new JTextField(); //2
	public void run() {
		Dimension ob = new Dimension(340, 200);
		Dimension q = new Dimension(130, 25);
		Dimension u = new Dimension(80, 25);
		o.setPreferredSize(q);
		p.setPreferredSize(q);
		panel.setPreferredSize(ob);
		add.setPreferredSize(u);
		sub.setPreferredSize(u);
		mul.setPreferredSize(u);
		div.setPreferredSize(u);
		label.setFont(new Font("Arial", Font.BOLD, 50));
		frame.add(panel);
		panel.add(o);
		panel.add(p);
		panel.add(add);
		panel.add(sub);
		panel.add(mul);
		panel.add(div);
		panel.add(label);
		frame.setVisible(true);
		add.addActionListener(this);
		sub.addActionListener(this);
		mul.addActionListener(this);
		div.addActionListener(this);
		frame.pack();
	}
	
	int add(int i, int e) {
		return i += e;
	}
	
	int div(int i, int e) {
		return i/e;
	}
	
	int sub(int i, int e) {
		return i-=e;
	}
	
	int mul(int i, int e) {
		return i*e;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==add) {
			String poo = o.getText();
			String ooo = p.getText();
			int wow = Integer.parseInt(poo);
			int woa = Integer.parseInt(ooo);
			int beth = add(wow, woa);
			String polly = beth+"";
			label.setText(polly);

		}
		else if(e.getSource()==sub) {
			String poo = o.getText();
			String ooo = p.getText();
			int wow = Integer.parseInt(poo);
			int woa = Integer.parseInt(ooo);
			int beth = sub(wow, woa);
			String polly = beth+"";
			label.setText(polly);		
	}
		else if(e.getSource()==mul) {
			String poo = o.getText();
			String ooo = p.getText();
			int wow = Integer.parseInt(poo);
			int woa = Integer.parseInt(ooo);
			int beth = mul(wow, woa);
			String polly = beth+"";
			label.setText(polly);		
	}
		else {
			String poo = o.getText();
			String ooo = p.getText();
			int wow = Integer.parseInt(poo);
			int woa = Integer.parseInt(ooo);
			int beth = div(wow, woa);
			String polly = beth+"";
			label.setText(polly);		
	}
	}
}