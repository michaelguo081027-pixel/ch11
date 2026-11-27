public class Elevator {
	private int topFloor, CurrentFloor, FloorsTravelled;
	
	public Elevator(int t){
		topFloor=t;
		CurrentFloor=1;
		FloorsTravelled=0;
	}
	
	public boolean goTo(int floor){
		if(floor<=topFloor&&floor!=CurrentFloor){
			FloorsTravelled+=Math.abs(floor-CurrentFloor);
			CurrentFloor=floor;
			return true;
		}
		return false;
	}
	
	public int getCurrentFloor(){
		return CurrentFloor;
	}
	
	public int getFloorsTravelled(){
		return FloorsTravelled;
	}
	
	public String toString(){
		return "Floor of "+CurrentFloor+" of "+topFloor;
	}
}

