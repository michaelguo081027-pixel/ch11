public class VendingMachine {
	private String snack;
	private int price, stock, credit;
	
	private static int sold=0;
	
	public VendingMachine(String snack, int stock, int price){
		this.snack=snack;
		this.price=price;
		this.stock=stock;
		this.credit=0;
	}
	
	public static int getTotalSold() { return sold; }
	
	public boolean insert(int c){
		if(this.stock>0)this.credit+=c;
		return false;
	}
	
	public int purchase(){
		if(this.stock>0&&this.credit>=this.price){
			sold++;
			this.stock--;
			this.credit-=this.price;
			return this.credit;
		}
		else return -1;
	}
	
	public int getCredit() { return credit; }
	
	public boolean isSoldOut(){
		return this.stock==0;
	}
	
	public int cancel(){
		if(this.purchase()!=-1){
			sold--;
			this.stock++;
			this.credit+=price;
		}
		return credit;
	}
	
	public String toString(){
		this.credit=0;
		return this.snack+": "+this.stock+" left @ "+
			   this.price+"c, credit "+this.credit+"c";
	}
}
