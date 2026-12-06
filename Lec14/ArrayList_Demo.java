package Lec14;

import java.util.*;

public class ArrayList_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> ll = new ArrayList<>();
		System.out.println(ll);
		System.out.println(ll.size());
		// add
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(1, -9);// index,element
		System.out.println(ll);
		// get
		System.out.println(ll.get(2));
		// remove
		System.out.println(ll.remove(2));
		System.out.println(ll);
		// update
		ll.set(2, -100);
		System.out.println(ll);
		Collections.sort(ll);
	//	Collections.reverse(ll);
		System.out.println(ll);
		

	}

}
