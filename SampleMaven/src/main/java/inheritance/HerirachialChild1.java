package inheritance;

public class HerirachialChild1  extends  Herirachial {
	public void child() {
		System.out.println("child");
	}

	public static void main(String[] args) {
		
		HerirachialChild1 obj = new HerirachialChild1();
		obj.parent();
		obj.child();

	}

}
