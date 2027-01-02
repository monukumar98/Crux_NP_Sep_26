package Lec19;

public class Combination_Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] candidates = new int[]{2, 3, 6, 7};
		int target = 7;
		Combination(candidates, target, "", 0);
	}
	public static void Combination(int[] coin, int amount, String ans,int idx) {
		// TODO Auto-generated method stub
		if(amount==0) {
			System.out.println(ans);
			return;
		}

		for (int i = idx; i < coin.length; i++) {
			if (amount >= coin[i]) {
				//amount -= coin[i];
				Combination(coin, amount-coin[i], ans + coin[i],i);
				//amount += coin[i];
			}
		}

	}
}
