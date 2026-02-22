import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class Pilgrimage {
	JFrame f = new JFrame("Destination");
	Pilgrimage(){
		final JLabel label = new JLabel();
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setSize(400,100);;
		JButton b = new JButton("Show");
		b.setBounds(200,100,75,20);
		String places[]= {"Choose","Varanasi","Bodhgaya","Kashi","Mathura"};
		final JComboBox cb = new JComboBox(places);
		cb.setBounds(50,100,90,20);
		f.add(cb);f.add(b);f.add(label);
		f.setLayout(null);
		f.setSize(350,350);
		f.setVisible(true);
		
		
	}
	public static void main(String[]args) {
		new Pilgrimage();
	}
}
