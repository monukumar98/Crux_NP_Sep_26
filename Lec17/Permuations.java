package Lec17;

public class Permuations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "abca";
		print(s, "");

	}

	public static void print(String ques, String ans) {
		// TODO Auto-generated method stub
		if (ques.length() == 0) {
			System.out.println(ans);
			return;
		}

		for (int i = 0; i < ques.length(); i++) {
			char ch = ques.charAt(i);
			String s1 = ques.substring(0, i);
			String s2 = ques.substring(i + 1);
			print(s1 + s2, ans + ch);
		}

	}

}
