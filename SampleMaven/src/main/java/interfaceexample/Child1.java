package interfaceexample;

public class Child1 implements ParentOneInte,ParentTwoInt{
public void  print() 
{
	System.out.println("multiple");
}
	public static void main(String[] args) {
		 Child1 obj = new Child1();
		 obj.display();
		 obj.inter();
		 obj.print();
		
	}
	@Override
	public void inter() {
		// TODO Auto-generated method stub
		System.out.println("parent2");
	}
	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("parent1");
	}

}
