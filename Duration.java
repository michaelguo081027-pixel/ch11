public class Duration {
	private int hours, minutes, seconds;
	
	public Duration(int hours, int minutes, int seconds){
		this.hours=hours;
		this.minutes=minutes;
		this.seconds=seconds;
		while(seconds>60){
			seconds-=60;
			minutes++;
		}
		while(minutes>60){
			minutes-=60;
			hours++;
		}
	}
	
	public Duration(int totalSeconds){
		this.hours=0;
		this.minutes=0;
		this.seconds=totalSeconds;
		while(seconds>3600){
			seconds-=3600;
			hours++;
		}
		while(seconds>60){
			seconds-=60;
			minutes++;
		}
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
		hours = this.hours + others.hours;
		minutes = this.minutes + others.minutes;
		seconds = this.seconds + others.seconds;
		if (seconds >= 60.0) {
			seconds -= 60.0;
			minutes++;
		}
		if (minutes >= 60) {
			minutes -= 60;
			hours++;
		}
		return new Duration(hours, minutes, seconds);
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
		return this.equals(other);
	}
	
	public String toString(){
		return this.hours+":"+this.minutes+":"+this.seconds;
	}
	
	private static int twoDigits(int n){
		if(n<10)return 0+n;
		else return n;
	}
}

