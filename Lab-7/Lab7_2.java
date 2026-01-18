import java.util.*;
class Book{
	private String author_name;
	public Book(String author_name){
		this.author_name=author_name;
	}
	public void display(){
		System.out.println(author_name);
	}
}
class book_publication extends Book{
	private String title;
	 public book_publication(String author_name,String title){
	 	super(author_name);
	 	this.title=title;
	 }
	 public void display(){
	 	super.display();
	 	System.out.println(title);
	 }

}
class paper_publication extends Book{
	private String title;
	 public paper_publication(String author_name,String title){
	 	super(author_name);
	 	this.title=title;
	 }
	  public void display(){
	 	super.display();
	 	System.out.println(title);
	 }

}

public class Lab7_2{
	public static void main(String[] args){

		Scanner sc=new Scanner(System.in);

	}
}