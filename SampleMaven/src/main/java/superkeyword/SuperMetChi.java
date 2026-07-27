package superkeyword;

public class SuperMetChi extends SuperMetPar {
	
	public void print() {
		System.out.println("child class");
		super.print();
	}

	public static void main(String[] args) {
		 

		SuperMetChi obj = new SuperMetChi();
		obj.print();
	}

}
