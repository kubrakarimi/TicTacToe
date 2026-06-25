

public enum Player
{
	//@formatter:off
	P1("User1", "X"),
	P2("User2", "O"),
	AI("Computer", "O"),
	NO(" ", " ");
	//@formatter:on
	
	public final String name;
	public final String mark;
	
	
	
	Player(final String name, final String mark)
	{
		this.name = name;
		this.mark = mark;
	}
	
	
	
	public Player getOpponent()
	{
		if (this == P1)
			return P2;
		if (this == P2)
			return P1;
		if( this == AI)
			return P1;
		return NO;
	}
	
	
	
	public Player getAiObject()
	{
		return AI;
	}
	
	public Player getPlayerObject(){
		return P1;
	}
}
