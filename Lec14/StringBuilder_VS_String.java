package Lec14;

public class StringBuilder_VS_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	String();
		StringBuilder();
	}

	public static void StringBuilder() {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 1000_000; i++) {
			sb.append(i);
		}
	}

	public static void String() {
		String s = "";
		for (int i = 0; i < 1000_000; i++) {
			s = s + i;
		}
	}

}
