package Lec19;

public class Queen_Combinatons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		int tq = 2;
		boolean[] board = new boolean[n];

		Combinaton(board, tq, "", 0,0);
	}

	public static void Combinaton(boolean[] board, int tq, String ans, int qpsf,int idx) {
		// TODO Auto-generated method stub
		if (qpsf == tq) {
			System.out.println(ans);
			return;
		}
		for (int i = idx; i < board.length; i++) {
			if (board[i] == false) {
				board[i] = true;
				Combinaton(board, tq, ans + "b" + i + "q" + qpsf, qpsf + 1,i+1);
				board[i] = false;
			}
		}

	}

}
