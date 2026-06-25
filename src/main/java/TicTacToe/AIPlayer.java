

public class AIPlayer
{
	private final Board gameBoard;
	
	public AIPlayer(final Board board)
	{
		this.gameBoard = board;
	}
	
	public Move getBestMove()
	{
		int bestScore = Integer.MIN_VALUE;
		Move bestMove = null;
		
		for (int r = 0; r < Board.SIZE; r++)
		{
			for (int c = 0; c < Board.SIZE; c++)
			{
				if (gameBoard.getBoard()[r][c].equals(Player.NO.mark))
				{
					gameBoard.getBoard()[r][c] = (Player.AI.mark);
					
					int score = minimax(gameBoard, 0, false);
					
					gameBoard.getBoard()[r][c] = (Player.NO.mark);
					
					if (score > bestScore)
					{
						bestScore = score;
						bestMove = new Move(r, c);
					}
				}
			}
		}
		return bestMove;
	}
	
	
	
	private int minimax(Board board, int depth, boolean isMax)
	{
		int score = board.evaluate();
		
		if (score == Board.WIN_SCORE)
			return score - depth;
		
		if (score == Board.LOSS_SCORE)
			return score + depth;
		
		if (board.isFull())
			return Board.DRAW_SCORE;
		
		if (isMax)
		{
			int best = Integer.MIN_VALUE;
			
			for (int r = 0; r < Board.SIZE; r++)
			{
				for (int c = 0; c < Board.SIZE; c++)
				{
					
					if (board.getBoard()[r][c].equals(Player.NO.mark))
					{
						board.getBoard()[r][c] = Player.AI.mark;
						
						best = Math.max(best, minimax(board, depth + 1, false));
						
						board.getBoard()[r][c] = Player.NO.mark;
					}
				}
			}
			
			return best;
		}
		
		else
		{
			int best = Integer.MAX_VALUE;
			
			for (int r = 0; r < Board.SIZE; r++)
			{
				for (int c = 0; c < Board.SIZE; c++)
				{
					
					if (board.getBoard()[r][c].equals(Player.NO.mark))
					{
						board.getBoard()[r][c] = Player.P1.mark;
						
						best = Math.min(best, minimax(board, depth + 1, true));
						
						board.getBoard()[r][c] = Player.NO.mark;
					}
				}
			}
			return best;
		}
	}
}
