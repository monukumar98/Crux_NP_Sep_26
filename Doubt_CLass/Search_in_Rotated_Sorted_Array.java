package Doubt_CLass;

public class Search_in_Rotated_Sorted_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 4, 5, 6, 7, 0, 1, 2 };
		int target = 0;
	}

	public static int Search(int[] arr, int target) {
		int lo = 0;
		int hi = arr.length - 1;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;
			if (arr[mid] == target) {
				return mid;
			} 
			else if (arr[mid] >= arr[lo]) {// upper line pe mid hai
				if(arr[lo]<=target && target<arr[mid]) {
					hi=mid-1;
				}
				else {
					lo=mid+1;
				}

			} 
			else {// lower line pe mid hai
				if(arr[hi]>=target && target>arr[mid]) {
					lo=mid+1;
				}
				else {
					hi=mid-1;
				}
			}
		}
		return -1;

	}

}
