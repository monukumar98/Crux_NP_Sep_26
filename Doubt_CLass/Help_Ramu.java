package Doubt_CLass;

import java.util.*;

public class Help_Ramu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t =sc.nextInt();
		while(t-->0) {
		int c1=sc.nextInt();
		int c2=sc.nextInt();
		int c3=sc.nextInt();
		int c4=sc.nextInt();
		int n=sc.nextInt();// number of rickshaws
		int m=sc.nextInt();// number of cabs
		int [] rickshaw= new int [n];
		int [] cab= new int [m];
		for (int i = 0; i < rickshaw.length; i++) {
			rickshaw[i]=sc.nextInt();
		}
		for (int i = 0; i < cab.length; i++) {
			cab[i]=sc.nextInt();
		}
		System.out.println(Min_Cost(c1,c2,c3,c4,rickshaw,cab));
		}

	}

	public static int Min_Cost(int c1, int c2, int c3, int c4, int[] rickshaw, int[] cab) {
		// TODO Auto-generated method stub
		int cost_rickshaw=0;
		for (int i = 0; i < rickshaw.length; i++) {
			cost_rickshaw+=Math.min(rickshaw[i]*c1, c2);
		}
		cost_rickshaw=Math.min(c3, cost_rickshaw);
		
		int cost_cab=0;
		for (int i = 0; i < cab.length; i++) {
			cost_cab+=Math.min(cab[i]*c1, c2);
		}
		cost_cab=Math.min(c3, cost_cab);
		return Math.min(c4, cost_cab + cost_rickshaw);
		
	}

}

