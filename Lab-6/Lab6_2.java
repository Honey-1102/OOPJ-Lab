class time{
	int hour;
	int minute;

	public time(int hour,int minute){
		this.hour=hour;
		this.minute=minute;
	}

	public void addition(int hour,int minute){
		this.minute+=minute;
		if(this.minute>59){
			this.hour++;
			this.minute-=60;
		}
		this.hour+=hour;
	}

	public void print(){
		System.out.println("Time= "+ this.hour + ":" + this.minute);
	}
}

public class Lab6_2{
	public static void main(String[] args){
		time t1=new time(5,35);
		t1.addition(2,35);
		t1.print();
	}
}