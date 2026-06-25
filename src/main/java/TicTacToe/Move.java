

import java.util.Objects;

public class Move
{
	public final int row;
	public final int col;
	
	
	
	public Move(final int row, final int col)
	{
		this.row = row;
		this.col = col;
	}
	
	
	
	@Override
	public boolean equals(Object o)
	{
		if (o == null || getClass() != o.getClass())
			return false;
		Move move = (Move) o;
		return row == move.row && col == move.col;
	}
	
	
	
	@Override
	public int hashCode()
	{
		return Objects.hash(row, col);
	}
	
	
	
	@Override
	public String toString()
	{
		return "Move{row=" + row + ", col=" + col + "}";
	}
	
	
	
	public boolean isValid()
	{
		return row >= 0 && row < Board.SIZE && col >= 0 && col < Board.SIZE;
	}
	
}
