package Lec12;

public class Find_the_Minimum_Area_to_Cover_All_Ones_I {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] grid = { { 0, 1, 0 }, { 1, 0, 1 } };
		System.out.println(Minimum_Area(grid));
	}

	public static int Minimum_Area(int[][] grid) {
		int minr = Integer.MAX_VALUE;
		int minc = Integer.MAX_VALUE;
		int maxr = Integer.MIN_VALUE;
		int maxc = Integer.MIN_VALUE;
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[0].length; j++) {
				if (grid[i][j] == 1) {
					minr = Math.min(i, minr);
					minc = Math.min(j, minc);
					maxr = Math.max(i, maxr);
					maxc = Math.max(j, maxc);
				}
			}
		}
		int len = maxr - minr + 1;
		int wid = maxc - minc + 1;
		return len * wid;
	}

}
