public class WordleGame {
	private int guesses;
	private String secret;
	private boolean solved;
	
	public WordleGame(String secret){
		this.secret=secret;
		this.guesses=6;
		this.solved=false;
	}
	
	public int getGuessesLeft(){
		return guesses;
	}
	
	public boolean isSolved(){
		return solved;
	}
	
	public boolean isOver(){
		return this.isSolved()==true || this.guesses<=0;
	}
	
	public String guess(String word){
		if(this.isOver()==false){
			String reply="";
			for(int i=0; i<word.length(); i++){
				if(word.substring(i, i+1).equals(secret.substring(i, i+1))){
					reply+="G";
				}else if(secret.contains(word.substring(i, i+1))){
					reply+="Y";
				}else reply+="-";
			}
			if(reply.equals("GGGGG"))solved=true;
			this.guesses--;
			return reply;
		}else return "GAME OVER";
	}
}

