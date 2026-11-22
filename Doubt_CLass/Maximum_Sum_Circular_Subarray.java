package Doubt_CLass;

public class Maximum_Sum_Circular_Subarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 5, -3, 5 };
		System.out.println(Maximum_Sum(arr));
	}

	public static int Maximum_Sum(int[] arr) {
		int linear_sum = kadanes_Algorithm(arr);
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
			arr[i] *= -1;
		}
		int mid_sum = kadanes_Algorithm(arr);
		int circular_sum = sum + mid_sum;
		if(circular_sum==0) {
			return linear_sum;
		}
		return Math.max(linear_sum, circular_sum);
	}

	public static int kadanes_Algorithm(int[] arr) {
		int ans = Integer.MIN_VALUE;
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			ans = Math.max(ans, sum);
			if (sum < 0) {
				sum = 0;
			}
		}
		return ans;

	}

}
