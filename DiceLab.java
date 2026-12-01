public class DiceLab {	
	public static void main (String[] args) {
		Die d61=new Die();
		Die d62=new Die();
		double percentage=Troll(d61, d62)/10;
		System.out.println(percentage+"%");
		Die d1=new Die();
		Die d2=new Die();
		Die d3=new Die();
		Die d4=new Die();
		Die d5=new Die();
		System.out.println(Yactzee(d1, d2, d3, d4, d5));
		Die d20=new Die(20);
		System.out.println(WhichLarger(Roll20(d20), TTroll(d61, d62)));
	}
	
	public static int Troll (Die a, Die b){
		int sum7=0;
		for(int i=0; i<999; i++){
			if(a.roll()+b.roll()==7)sum7++;
		}
		return sum7;
	}
	
	public static int Yactzee (Die a, Die b, Die c, Die d, Die e){
		int shake=0;
		while(!(a.matches(b)&&a.matches(c)&&a.matches(d)&&a.matches(e)
				&&b.matches(c)&&b.matches(d)&&b.matches(e)&&c.matches(d)
				&&c.matches(e)&&d.matches(e))){
					shake++;
					a.roll();
					b.roll();
					c.roll();
					d.roll();
					e.roll();
		}
		return shake;
	}
	
	public static int Roll20(Die dice){
		int plus15=0;
		for(int i=0; i<9999; i++){
			if(dice.roll()>=15)plus15++;
		}
		return plus15;
	}
	
	public static int TTroll(Die a, Die b){
		int sum9=0;
		for(int i=0; i<9999; i++){
			if(a.roll()+b.roll()==9)sum9++;
		}
		return sum9;
	}
	
	public static String WhichLarger(int a, int b){
		if(a>b)return "A d20 roll of 15 or more is more likely than a 2d6 roll totalling 9 or more.";
		else if(a<b)return "A 2d6 roll totalling 9 or more is more likely than a d20 roll of 15 or more.";
		else return "They are equally likely to occur.";
	}
}

