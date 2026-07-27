package superkeyword;

public class SuperVarChi extends SuperVarPar{
	
	 
	public void print()
	{
		String color = "pink";


		System.out.println(color);
		System.out.println(super.color);
	}
	

	public static void main(String[] args) {
		 SuperVarChi obj = new  SuperVarChi();
		 obj.print();

	}

}
