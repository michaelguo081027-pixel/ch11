public class RunningRobot {
	/**
	 * Bolt at (5, 7) facing N
	 * Bolt at (-5, 7) facing W
	 * 12
	 * 17
	 */
	public static void main (String[] args) {
		Robot d = new Robot("Dummy", 0, 0);
		for(int i=0; i<4; i++){
			d.forward(5);
			d.turnRight();
		}
		System.out.println(d.getDistanceTravelled());
		Robot r = new Robot("Robot", 1, 1);
		moveTo(r, -4, 7);
		moveTo(r, 0, 0);
		System.out.println(r.sameSpot(d));
		Robot b = new Robot("Bot", 0, 0);
		int n=1;
		while(b.distanceTo(d)<=20){
			b.forward(n);
			b.turnRight();
			n++;
		}
		System.out.println(b);
		System.out.println(b.getDistanceTravelled());
	}
	
	public static void moveTo(Robot r, int targetX, int targetY){
		int x=r.getX();
		int y=r.getY();
		if(targetY-y>=0)r.forward(targetY-y);
		else{
			while(!r.getHeading().equals("S"))r.turnLeft();
			r.forward(y-targetY);
		}
		if(targetX-x>=0){
			while(!r.getHeading().equals("E"))r.turnLeft();
			r.forward(targetX-x);
		}else{
			while(!r.getHeading().equals("W"))r.turnLeft();
			r.forward(x-targetX);
		}
	}
}

