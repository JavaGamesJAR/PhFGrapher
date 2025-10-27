//Calculates standard deviation and arithmetical average for a set of numbers

public class StandDeviat {

	public static void main(String[] args) 
	{
		double[] x = new double[]{
									1.244,1.659,1.861
		};
		
		double xavg = 0;
		
		for(int i = 0; i<x.length; i++)
		{
			xavg += x[i];
			
		}
		xavg/=x.length;
		
		double S = 0;
		
		for(int i = 0; i<x.length; i++)
		{
			S+=(x[i]-xavg)*(x[i]-xavg);
			
			
		}
		S/=x.length*(x.length-1);
		
		S = Math.sqrt(S);
		
		System.out.println(xavg+" " +S);

	}

}
