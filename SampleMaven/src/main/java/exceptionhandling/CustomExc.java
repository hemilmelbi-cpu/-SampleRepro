package exceptionhandling;

public class CustomExc {
	public static void main(String[] args) throws VotingException {
		int age= 10;
		if(age>=18) {
			System.out.println("eligible");
		}
		else 
		{
			throw new VotingException("can't vote");
		}
		// TODO Auto-generated method stub

	}


}
