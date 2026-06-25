
public class Board
{
	public static final int		SIZE	= 3;
	
	private final String[][]	board	= new String[SIZE][SIZE];
	
	public static final int WIN_SCORE  = 10;
	public static final int LOSS_SCORE = -10;
	public static final int DRAW_SCORE = 0;
	
	public Board()
	{
		
		initializeBoard();
	}
	
	public void initializeBoard()
	{
		for (int r = 0; r < SIZE; r++)
		{
			for (int c = 0; c < SIZE; c++)
			{
				board[r][c] = Player.NO.mark;
			}
		}
	}
	public String[][] getBoard()
	{
		return board;
	}
	

	public boolean placeMove(final Move move, final Player player)
	{
		if (!move.isValid())
		{
			return false;
		}
		if (!board[move.row][move.col].equals(Player.NO.mark))
		{
			return false;
		}
		
		board[move.row][move.col] = player.mark;

		return true;
	}
	
	
	
	public boolean isFull()
	{
		for (int r = 0; r < SIZE; r++)
		{
			for (int c = 0; c < SIZE; c++)
			{
				if (board[r][c].equals(Player.NO.mark))
				{
					return false;
				}
			}
		}
		return true;
	}
	
	
	
	public boolean isRowWinner(Player player)
	{
		for (int r = 0; r < SIZE; r++)
		{
			boolean winner = true;
			
			for (int c = 0; c < SIZE; c++)
			{
				if (!board[r][c].equals(player.mark))
				{
					winner = false;
					break;
				}
			}
			
			if (winner)
			{
				return true;
			}
		}
		return false;
	}

	
	public boolean isColumnWinner(Player player)
	{
		for (int c = 0; c < SIZE; c++)
		{
			boolean win = true;
			
			for (int r = 0; r < SIZE; r++)
			{
				if (!board[r][c].equals(player.mark))
				{
					win = false;
					break;
				}
			}
			
			if (win)
			{
				return true;
			}
		}
		
		return false;
	}
	
	
	public boolean isDiagonal1Winner(Player player)
	{
		for (int i = 0; i < SIZE; i++)
		{
			if (!board[i][i].equals(player.mark))
			{
				return false;
			}
		}
		
		return true;
	}
	
	
	public boolean isDiagonal2Winner(Player player)
	{
		for (int i = 0; i < SIZE; i++)
		{
			if (!board[i][SIZE - 1 - i].equals(player.mark))
			{
				return false;
			}
		}
		
		return true;
	}
	
	
	public boolean isWinner(Player player)
	{
		return isRowWinner(player)
				|| isColumnWinner(player)
				|| isDiagonal1Winner(player)
				|| isDiagonal2Winner(player);
	}
	
	public int evaluate()
	{
		if (isWinner(Player.AI))
			return WIN_SCORE;
		
		if (isWinner(Player.P1))
			return LOSS_SCORE;
		
		return DRAW_SCORE;
	}
	
	public void resetBoard()
	{
		initializeBoard();
	}
	
	
	
	@Override
	public String toString()
	{
		final StringBuilder builder = new StringBuilder();
		builder.append("\n    0   1   2\n");
		
		for (int r = 0; r < SIZE; r++)
		{
			builder.append(r).append("   ");
			for (int c = 0; c < SIZE; c++)
			{
				builder.append(board[r][c]);
				if (c < SIZE - 1)
					builder.append(" | ");
			}
			builder.append("\n");
			if (r < SIZE - 1)
			{
				builder.append("   -----------\n");
			}
		}
		builder.append("\n");
		return builder.toString();
	}
}
