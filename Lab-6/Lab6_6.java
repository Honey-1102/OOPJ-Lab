class count{
	static int objectcounter=0;
	public count(){
		objectcounter++;
	}
}
public class Lab6_6{
	public static void main(String[] args){
		count c1=new count();
		count c2=new count();
		System.out.println("No. of object: "+count.objectcounter);
	}
}