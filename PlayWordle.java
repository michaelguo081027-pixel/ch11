import java.util.Scanner;

public class PlayWordle {
	public static void main (String[] args) {
		Scanner in = new Scanner(System.in);
		String Guess;
		WordleGame game = new WordleGame("     ");
		System.out.println("Welcome to Wordle Game, enter a 5-letter "+
							"word (all captials) to guess the word.");
		System.out.println("Hints: G = This letter is at this position,");
		System.out.println("       Y = This letter is in the word but not at this position,");
		System.out.println("       - = This letter is not in this word.");
		System.out.print(game.getGuessesLeft());
		System.out.print(" guess left, enter your word here: ");
		Guess = in.nextLine();
		while(game.getGuessesLeft()>0){
			System.out.println(game.guess(Guess));
			System.out.print(game.getGuessesLeft());
			System.out.print(" guess left, enter your word here: ");
			if(game.isOver()==false)Guess=in.nextLine();
			else break;
		}
		if(game.isSolved()==true){
			System.out.print(game.guess(Guess));
			System.out.println("--YOU WIN!");
		}else{
			System.out.print(game.guess(Guess));
			System.out.println("--Better luck next time!");
		}
	}
}

