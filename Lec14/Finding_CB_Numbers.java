package Lec14;

import java.util.Scanner;

public class Finding_CB_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String s = sc.next();
		print(s);

	}

	public static void print(String s) {
		int c = 0;
		boolean[] visited = new boolean[s.length()];

		for (int len = 1; len <= s.length(); len++) {
			for (int j = len; j <= s.length(); j++) {
				int i = j - len;
				long num = Long.parseLong(s.substring(i, j));// i to j-1
				if (isCbnumber(num) && ischarvisited(visited, i, j - 1)) {
					c++;
				}
			}
		}
		System.out.println(c);
	}

	public static boolean ischarvisited(boolean[] visited, int si, int ei) {
		// TODO Auto-generated method stub
		for (int i = si; i <= ei; i++) {
			if (visited[i]) {
				return false;
			}
		}
		for (int i = si; i <= ei; i++) {
			visited[i] = true;
		}
		return true;
	}

	public static boolean isCbnumber(long num) {
		if (num == 0 || num == 1) {
			return false;
		}
		int[] ar = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29 };
		for (int i = 0; i < ar.length; i++) {
			if (num == ar[i]) {
				return true;
			}
		}
		for (int i = 0; i < ar.length; i++) {
			if (num % ar[i] == 0) {
				return false;
			}
		}
		return true;
	}

}
