public class Temperature {
	private double celsius;
	
	public Temperature(double celsius){
		this.celsius=celsius;
	}
	
	public static Temperature fromFahrenheit(double Fahrenheit){
		double celsius=(Fahrenheit-32)*5/9;
		Temperature FtoC=new Temperature(celsius);
		return FtoC;
	}
	
	public double getCelsius() { return celsius; }
	
	public double getFahrenheit(){
		return celsius * 9/5 + 32;
	}
	
	public boolean isFreezing(){
		return celsius<0;
	}
	
	public boolean warmerThan(Temperature t){
		return this.celsius>t.celsius;
	}
	
	public void warm(double add){
		this.celsius+=add;
	}
	
	public boolean equals(Temperature t){
		return this.getCelsius()==t.getCelsius();
	}
	
	public String toString(){
		return this.celsius+" C";
	}
}
