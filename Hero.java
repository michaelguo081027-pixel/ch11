public class Hero {
	private int maxHP, power, HP;
	private String name;
	
	public static int count=0;
	
	public Hero (String name, int maxHP, int power){
		this.name=name;
		this.maxHP=maxHP;
		this.HP=maxHP;
		this.power=power;
		count++;
	}
	
	public String getName(){
		return name;
	}
	
	public int getMaxHP(){
		return maxHP;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		return count;
	}
	
	public boolean isDefeated(){
		return HP==0;
	}
	
	public void takeDamage(int amount){
		HP-=amount;
		if(HP<=0)HP=0;
	}
	
	public void heal(int amount){
		if(isDefeated()==false){
			HP+=amount;
			if(HP>maxHP)HP=maxHP;
		}
	}
	
	public boolean attack(Hero target){
		if(this.name!=target.name && this.isDefeated()==false){
			target.takeDamage(this.power);
			return true;
		}
		else return false;
	}
	
	public String toString(){
		if(this.HP>0)return name+" [HP "+HP+"/"+maxHP+"]";
		else return name+" [DEFEATED]";
	}
}

