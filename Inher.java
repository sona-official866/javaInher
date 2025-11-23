class Animal

{
	int leg=4;


public static void eat(){
	System.out.println("animal is eating");
}	

public static void walk(){
	System.out.println("animal is walking");
}
}

class  dog extends Animal{
	Boolean canBark=true;
	
}
	
	

class call 
{
	public static void main(String[] args) 
	{
		dog s1=new dog();
		System.out.println(s1.leg);
		dog.eat();
	}

}