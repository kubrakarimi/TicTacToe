

import java.util.*;

public class GameConsole
{
	
	final         Scanner              scanner     = new Scanner(System.in);
	final         Map<Integer, String> gameModeMap = new HashMap<Integer, String>();
	private final Board                board;
	private       Player               currentPlayer;
	
	
	
	public GameConsole(final Board board)
	{
		this.board = board;
		this.currentPlayer = Player.P1;
		
		gameModeMap.put(1, "Player1 Vs Player2");
		gameModeMap.put(2, "Player1 Vs Computer");
	}
	
	
	
	public void play()
	{
		System.out.println("================================");
		System.out.println("        Tic Tac Toe Game        ");
		System.out.println("================================");
		
		while (true)
		{
			System.out.println("Choose the game mode:");
			
			for (final Map.Entry<Integer, String> entry : gameModeMap.entrySet())
			{
				System.out.println(entry.getKey() + ": " + entry.getValue());
			}
			
			final int actions = this.scanner.nextInt();
			final String gameModeID = gameModeMap.get(actions);
			if (gameModeID != null)
			{
				System.out.println(gameModeID);
			}
			
			switch (actions)
			{
			case 1 -> defaultMode();
			case 2 -> aiMode();
			default ->
			{
				System.out.println("Exiting...");
				return;
			}
			}
		}
	}
	
	
	
	public Move getNextMove(final Scanner scanner)
	{
		System.out.println("Please enter your move 'row col' (0-2) or 'quit': ");
		while (true)
		{
			String line = scanner.nextLine().trim();
			if (line.isEmpty())
			{
				continue;
			}
			if (line.equalsIgnoreCase("quit"))
			{
				return null;
			}
			try
			{
				final String[] parts = line.split(" ");
				if (parts.length != 2)
				{
					System.out.println("Please enter exactly two numbers separated by space:");
					continue;
				}
				final int row = Integer.parseInt(parts[0]);
				final int col = Integer.parseInt(parts[1]);
				
				final Move move = new Move(row, col);
				
				if (move.isValid())
				{
					return move;
				}
				{
					System.out.println("Invalid move! Please enter numbers between 0 and 2.");
				}
			}
			catch (final NumberFormatException e)
			{
				System.out.println("Please enter valid numbers");
			}
		}
	}
	
	
	
	private void aiMode()
	{
		board.resetBoard();
		currentPlayer = Player.AI;
		AIPlayer ai = new AIPlayer(board);
		while (true)
		{
			System.out.println(board);
			if (currentPlayer == Player.P1)
			{
				System.out.println("Player (" + Player.P1.mark + "):");
				Move move = getNextMove(scanner);
				if (move == null)
				{
					System.out.println("Game Over!");
					break;
				}
				if (!board.placeMove(move, currentPlayer))
				{
					System.out.println("Invalid move!");
					continue;
				}
			}
			else
			{
				System.out.println("Computer is thinking...");
				Move aiMove = ai.getBestMove();
				board.placeMove(aiMove, Player.AI);
				System.out.println("Computer played: " + aiMove.row + " " + aiMove.col);
			}
			if (checkGameOver())
			{
				break;
			}
			currentPlayer = currentPlayer.getOpponent();
		}
	}
	
	
	private void defaultMode()
	{
		board.resetBoard();
		currentPlayer = Player.P1;
		while (true)
		{
			System.out.println(board);
			System.out.println("Current Player : " + currentPlayer.name + "(" + currentPlayer.mark + ")");
			
			final Move move = getNextMove(scanner);
			
			if (move == null)
			{
				System.out.println("Game ended");
				break;
			}
			if (!board.placeMove(move, currentPlayer))
			{
				System.out.println("Invalid move!");
				continue;
			}
			if (checkGameOver())
			{
				break;
			}
			currentPlayer = currentPlayer.getOpponent();
		}
	}
	
	
	
	private boolean checkGameOver()
	{
		if (board.isWinner(Player.P1))
		{
			System.out.println(board);
			System.out.println("Player 1 wins!");
			board.resetBoard();
			return true;
		}
		if (board.isWinner(Player.AI))
		{
			System.out.println(board);
			System.out.println("Computer wins!");
			board.resetBoard();
			return true;
		}
		if (board.isFull())
		{
			System.out.println(board);
			System.out.println("Draw!");
			board.resetBoard();
			return true;
		}
		return false;
	}
}
