import java.util.Scanner;

public class PlayWordle {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		String Guess;
		WordleGame game = new WordleGame("GUESS");
		System.out.println("Welcome to Wordle Game, enter a 5-letter "+
							"word (all captials) to guess the word.");
		System.out.println("Use hints to help you. Hints info:");
		System.out.println("G = This letter is at this position,");
		System.out.println("Y = This letter is in the word but not at this position,");
		System.out.println("- = This letter is not in this word.");
		System.out.println("Try to guess before running out of guesses. Good luck!");
		System.out.print(game.getGuessesLeft());
		System.out.print(" guess left, enter your word here: ");
		Guess = in.nextLine();
		while(game.getGuessesLeft()>0){
			System.out.println("Hint: "+game.guess(Guess));
			System.out.print(game.getGuessesLeft());
			System.out.print(" guess left, enter your word here: ");
			if(game.isOver()==false)Guess=in.nextLine();
			else break;
		}
		if(game.isSolved()==true){
			System.out.println(game.guess(Guess));
			System.out.println("AWESOME: YOU WIN!");
		}else{
			System.out.println(game.guess(Guess));
			System.out.println("One word: AWFUL.");
		}
		System.out.println("Thank you for playing this game!");
		System.out.println("Press Enter to exit game.");
	}
}

