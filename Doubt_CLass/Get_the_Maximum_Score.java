package Doubt_CLass;

public class Get_the_Maximum_Score {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = { 2, 4, 5, 8, 10 };
		int[] arr2 = { 4, 6, 8, 9 };
	}

	public static int Maximum_Score(int[] arr1, int[] arr2) {
		int i = 0, j = 0, s1 = 0, s2 = 0;
		long ans = 0;
		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] < arr2[j]) {
				i++;
			} else if (arr1[i] > arr2[j]) {
				j++;
			} else {
				long sum1 = sum(arr1, s1, i);
				long sum2 = sum(arr2, s2, j);
				ans += Math.max(sum1, sum2);
				i++;
				j++;
				s1 = i;
				s2 = j;

			}
		}
		long sum1 = sum(arr1, s1, arr1.length - 1);
		long sum2 = sum(arr2, s2, arr2.length - 1);
		ans += Math.max(sum1, sum2);
		ans = ans % 1000000007;
		return (int)ans;
	}

	public static long sum(int[] arr, int si, int ei) {
		// TODO Auto-generated method stub
		long x = 0;
		for (int i = si; i <= ei; i++) {
			x = x + arr[i];
		}
		return x;
	}

}
