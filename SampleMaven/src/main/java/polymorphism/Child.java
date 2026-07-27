package polymorphism;

public class Child extends Parent {
	
	public void print(int a, int b) {
		int c = a-b;
		System.out.println(c);
		super.print(5,4);
	}

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
Child obj= new Child();
obj.print(10,5);
}

}
