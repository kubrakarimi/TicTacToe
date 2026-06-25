

public class MainConsole
{
	public static void main(final String[] args)
	{
		final Board board = new Board();
		final GameConsole game = new GameConsole(board);
		game.play();
	}
}
