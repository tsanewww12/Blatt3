package h1;

public class H1_main {

	public static void main(String[] args) {
		double guthaben = -7;
		double monEingang = 200;
		int rating = 12;
		boolean warnhinweis= false;
		boolean negativ= false;
		if (guthaben <0)
		{ negativ=true;}
		if(guthaben>0)
		{
			rating=rating+3;
		}
		else if(guthaben==0)
		{
			rating=rating+2;
		}
		else 
		{
			if (monEingang>=guthaben)
		{
			rating=rating+1;}
			else if(monEingang<guthaben)
			{
						rating=rating-1;}
		}
		if (guthaben<0&&monEingang<guthaben&&rating<0)
		{
		warnhinweis=true;
		}
		System.out.println("negativ=" + negativ + ", rating=" + rating + ", warnhinweis=" + warnhinweis);
		
		

	}

}
