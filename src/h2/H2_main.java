package h2;

public class H2_main {

	public static void main(String[] args) {
		int jahr = 2003;
		boolean schalt = jahr%4==0&&(jahr%400==0||jahr%100!=0);
		if(schalt)
		{
			schalt=true;
			System.out.println("Das Jahr " + jahr + " ist gerade");
		}
		else
		{
			System.out.println("Das Jahr " + jahr + " ist ungerade");
		}
		

	}

}
