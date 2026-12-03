public class Color {
	/**
	 * 1) Because c2 is assigned as c1, and Color is considered as a
	 * 	  mutable object, so when c1 changes, c2 also need to change.
	 * 2) Because after toString method is used, comparation will be 
	 *    comparing two Strings instead of two values. So equals must 
	 *    be used.
	 * 3) Because inverse method creates a new Color, so c4 does not 
	 *    change.
	 */ 
	public static void main (String[] args) {
		RGBColor gradient = new RGBColor(255, 0, 0);
		RGBColor paint = new RGBColor(153, 101, 101);
		for(int i=0; i<6; i++){
			System.out.println(gradient);
			System.out.println(gradient.toHex());
			gradient.mix(paint);
		}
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

