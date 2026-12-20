package _08_pig_latin;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

import game_tools.Sound;

public class PigLatinUI implements ActionListener {
	JFrame frame = new JFrame("PIG LATIN TRANSLATOR");
	JPanel panel = new JPanel();
	
	JTextField eng = new JTextField();
	JTextField pig = new JTextField();
	
	JButton on = new JButton(">>");
	JButton tw = new JButton("<<");
	JButton say = new JButton("speak");
	
	PigLatinTranslator plt = new PigLatinTranslator();
	
	public static void main(String[] args) {
		new PigLatinUI().setup();
		
	}
	public void setup() {
		Dimension ob = new Dimension(920, 35);
		Dimension q = new Dimension(340, 25);
		Dimension u = new Dimension(48, 25);
		Dimension i = new Dimension(80, 25);
		panel.setPreferredSize(ob);
		eng.setPreferredSize(q);
		pig.setPreferredSize(q);
		on.setPreferredSize(u);
		tw.setPreferredSize(u);
		say.setPreferredSize(i);
		frame.add(panel);
		panel.add(eng);
		panel.add(on);
		panel.add(tw);
		panel.add(pig);
		panel.add(say);
		on.addActionListener(this);
		tw.addActionListener(this);
		say.addActionListener(this);
		frame.setVisible(true);
		frame.pack();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==on) {
			System.out.println("hi");
			String one = plt.translateEnglishToPigLatin(eng.getText());
			pig.setText(one);
		}
		else if(e.getSource()==tw) {
			System.out.println("cotton candy");
			String two = plt.translatePigLatinToEnglish(pig.getText());
			eng.setText(two);
		}
		else {
			Sound.speak(pig + "");
		}
		
	}

}
