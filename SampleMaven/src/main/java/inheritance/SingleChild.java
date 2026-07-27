package inheritance;

public class SingleChild extends SingleParent {
	public void AddSum() {
	int a=2;
	int b=3;
	int c=a+b;
	
		System.out.println(c);
	}

	public static void main(String[] args) {
		SingleChild obj =new SingleChild();
		obj.AddSum();
		obj.display();
		
		
		// TODO Auto-generated method stub

	}

}
