package abstraction;

public class Child extends Parent {

	public static void main(String[] args) {
		
		Child obj = new Child();
		obj.display();
		obj.print();
		// TODO Auto-generated method stub

	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("hai");
	}

	@Override
	public void print() {
		System.out.println("print");
		// TODO Auto-generated method stub
		
	}

}
