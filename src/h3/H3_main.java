package h3;

public class H3_main {

	public static void main(String[] args) {
		int max=5;
		int fix=2;
		int wartend=12;
		boolean istVoll=true;
		istVoll=(fix==max);
		if(!istVoll)
		{
			int a =max-fix;
			if(a>wartend)
			{fix=fix+wartend;
			wartend=0;
			istVoll = (fix == max);
			System.out.println("Fixplätze: " + fix + " Warteliste: " + wartend + " keine weiteren Fixplätze: " + (istVoll)  );
			
			}
			else if(a==wartend)
			{
				fix=fix+a;
				wartend=0;
				istVoll = (fix == max);
				System.out.println("Fixplätze: " + fix + " Warteliste: " + wartend + " keine weiteren Fixplätze: " + istVoll  );
			
			}
			else if (a<wartend)
			{
				fix=fix+a;
				wartend=wartend -a ;
				istVoll = (fix == max);
				System.out.println("Fixplätze: " + fix + " Warteliste: " + wartend + " keine weiteren Fixplätze: " + istVoll  );
			
			}
			
		}
		else if(istVoll)
		{
			System.out.println("Fixplätze: " + fix + " Warteliste: " + wartend + " keine weiteren Fixplätze: " + istVoll  );
		}

	}

}
