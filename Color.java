public class Color {
	/**
	 * 
	 */ 
	public static void main (String[] args) {
		RGBColor gradient = new RGBColor(255, 0, 0);
		RGBColor teal = new RGBColor(14, 91, 102);
		RGBColor amber = new RGBColor(155, 20, 88);
		RGBColor paper = new RGBColor(242, 243, 241);
		System.out.println(darkest(teal, amber, paper));
		System.out.println(darkest(teal, amber, paper)==teal);
	}
	
	public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		if(a.brightness()<b.brightness()&&a.brightness()<c.brightness())return a;
		else if(b.brightness()<c.brightness())return b;
		else return c;
	}
}

