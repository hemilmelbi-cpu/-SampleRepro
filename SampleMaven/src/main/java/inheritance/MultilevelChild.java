package inheritance;

public class MultilevelChild extends MultilevelParent {

	public void child()
	{
		System.out.println("child");
	}
	public static void main(String[] args) {
		MultilevelChild obj= new MultilevelChild();
		obj.grandparent();
		obj.parent();
		obj.child();
		// TODO Auto-generated method stub

	}

}
