package interfaceexample;

public class Child  implements Parent{
	
	public void Par()
	{
		System.out.println("hehihi");
	}

	public static void main(String[] args) {
		Child obj = new Child();
		obj.display();
		obj.print();
		obj.Par();
		Parent obj1 = new Child();//reference creation for interface
		obj1.display();
		obj1.print();
		 
	}

	@Override
	public void display() {
		System.out.println("interface");
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public void print() {
		System.out.println("Child");
		// TODO Auto-generated method stub
		
	}

}
