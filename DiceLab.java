public class DiceLab {	
	public static void main (String[] args) {
		Die d1=new Die();
		Die d2=new Die();
		int sum7=0;
		int n=0;
		while(n<999){
			int a=d1.roll();
			int b=d2.roll();
			if(a+b==7)sum7++;
			n++;
		}
		double percentage=sum7/1000;
		System.out.printf("%.3f\n", percentage);
	}
}

