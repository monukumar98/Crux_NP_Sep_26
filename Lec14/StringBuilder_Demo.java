package Lec14;

public class StringBuilder_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder();// 16
		System.out.println(sb.capacity());
		sb.append("gsf");
		sb.append(12);
		sb.append(true);
		sb.append('c');
		sb.append("ankita");
		System.out.println(sb.length());
		System.out.println(sb);
		System.out.println(sb.substring(1, 4));
		System.out.println(sb.reverse());
		String s=sb.toString();
	//	sb.append(s);
		System.out.println(sb.charAt(2));

	}
	

}
