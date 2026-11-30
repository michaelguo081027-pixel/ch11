public class Duration {
	private int hours, minutes, seconds;
	
	public Duration(int hours, int minutes, int seconds){
		while(seconds>=60){
			seconds-=60;
			minutes++;
		}
		while(minutes>=60){
			minutes-=60;
			hours++;
		}
		this.hours=hours;
		this.minutes=minutes;
		this.seconds=seconds;
	}
	
	public Duration(int totalSeconds){
		while(totalSeconds>=3600){
			totalSeconds-=3600;
			hours++;
		}
		while(totalSeconds>60){
			seconds-=60;
			minutes++;
		}
		this.hours=hours;
		this.minutes=minutes;
		this.seconds=totalSeconds;
	}
	
	public int getSeconds(){
		return this.seconds;
	}
	
	public int getMinutes(){
		return this.minutes;
	}
	
	public int getHours(){
		return this.hours;
	}
	
	public int getTotalSeconds(){
		return this.hours*3600+this.minutes*60+this.seconds;
	}
	
	public Duration add(Duration others) {
		Duration sum = new Duration(hours, minutes, seconds);
		sum.hours = this.hours + others.hours;
		sum.minutes = this.minutes + others.minutes;
		sum.seconds = this.seconds + others.seconds;
		if (seconds >= 60) {
			seconds -= 60;
			minutes++;
		}
		if (minutes >= 60) {
			minutes -= 60;
			hours++;
		}
		return sum;
	}
	
	public void increment(int secs){
		this.seconds+=secs;
		while(seconds>60){
			seconds-=60;
			minutes++;
		}
		while(minutes>60){
			minutes-=60;
			hours++;
		}
	}
	
	public boolean equals(Duration other){
		return this.getTotalSeconds()==other.getTotalSeconds();
	}
	
	public String toString(){
		return this.hours+":"+twoDigits(this.minutes)+":"+twoDigits(this.seconds);
	}
	
	private static String twoDigits(int n){
		if(n<10)return "0"+n;
		else return Integer.toString(n);
	}
}

