package Lec18;

import java.util.ArrayList;
import java.util.List;

public class Lexicographical_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 1000;
//		System.out.println(0);
		List<Integer> ll = new ArrayList<>();
//		ll.add(0);
		for (int i = 1; i <= 9; i++) {
			Lexicographical(i, n, ll);
		}

	}

	public static void Lexicographical(int curr, int n, List<Integer> ll) {
		if (curr > n) {
			return;

		}
		// System.out.println(curr);
		ll.add(curr);
		for (int i = 0; i <= 9; i++) {
			Lexicographical(curr * 10 + i, n, ll);
		}
	}

}
