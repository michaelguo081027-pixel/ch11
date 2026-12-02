public class ClickCounter {
	private int threshold, count;
	
	public ClickCounter(int threshold){
		this.count=0;
		this.threshold=threshold;
	}
	
	public int getCount(){ return count; }
	
	public void click(){ if(count<threshold)this.count++; }
	
	public boolean isFull(){ return this.count==this.threshold; }
	
	public void reset(){ this.count=0; }
	
	public String toString(){ return "Count: "+count+"/"+threshold; }
}
