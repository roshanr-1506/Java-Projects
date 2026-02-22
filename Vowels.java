import javax.swing.*;
public class Vowels {
	public static void main (String args[]) {
		String Str;
		int numVowels;
		
		Str=JOptionPane.showInputDialog(null,"Enter string");
		numVowels=countVowels(Str);
		JOptionPane.showMessageDialog(null, numVowels +"vowel/s detected from the input");
	}
	static int countVowels(String text) {
		int count = 0;
		text = text.toLowerCase();
		
		for(int i=0;i<text.length();i++) {
			char c = text.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
				count++;
			}
		}
		return count;
	}

}
