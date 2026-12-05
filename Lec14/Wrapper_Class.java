package Lec14;

public class Wrapper_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		Integer a1 = 12;
		System.out.println(a);
		System.out.println(a1);
		Long l = 9l;
		char ch = 'a';
		Character ch1 = ch;// Auto-Boxing
		a = a1; // Un-Boxing

		Integer c1 = 18;
		Integer c2 = 18;
		Integer c3 = 181;
		Integer c4 = 181;
		System.out.println(c1 == c2);
		System.out.println(c3 == c4);
		Character ch2='a';
		Character ch3='a';
		System.out.println(ch2==ch3);

	}

}
