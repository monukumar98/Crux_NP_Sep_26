package Lec13;

public class String_Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = "Hello";
		String s3 = new String("Hello");
		String s4 = new String("Hello");
		s2=s2+"okay";
		s3=s3.concat("lol");
		System.out.println(s3);
		String s5 = "Hey"+"Bye";
		System.out.println(s5.charAt(1));
	}

}
