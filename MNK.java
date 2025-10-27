import javax.swing.JFrame;

//Given a set of points (x,y) and error of Sy a fitting line is built and plotted
public class MNK {

	public static void main(String[] args) 
	{
		double[] y = {-5,-4,-5,-4,-3.5,-3.2,-2.8,-2.5,-2.1,-1.8,-1.6,-1.5,-1.2,-0.9};
		double[] x = {20,25,30,35,40,45,50,55,60,65,67,70,75,80};
		double[] Sy = {0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1,0.1};

		//Formulae from Mitin-Rusakov
		double S1 = 0; //Sigma x_i^2/S_i^2
		double S2 = 0; //Sigma 1/S_i^2
		double S3 = 0; //Sigma x_i*y_i/S_i^2
		double S4 = 0; //Sigma y_i/S_i^2
		double S5 = 0; //Sigma x_i/S_i^2
		System.out.println(x.length);
		
		for(int i = 0; i<x.length; i++)
		{
			S1+=x[i]*x[i]/(Sy[i]*Sy[i]);
			S2+=1/(Sy[i]*Sy[i]);
			S3+=x[i]*y[i]/(Sy[i]*Sy[i]);
			S4+=y[i]/(Sy[i]*Sy[i]);
			S5+=x[i]/(Sy[i]*Sy[i]);
			
		}
		
		double D = S1*S2-S5*S5;
		double Da = S3*S2-S4*S5;
		double Db = S1*S4-S5*S3;
		
		double a = Da/D;
		double b = Db/D;
		
		double Sa = Math.sqrt(S2/D);
		double Sb = Math.sqrt(S1/D);
		
		double chi2 = 0;
		
		for(int i = 0; i<x.length; i++)
		{
			chi2+=sq((a*x[i]+b-y[i])/Sy[i]);
			
		}
		
		System.out.println("A: "+a);
		System.out.println("B: "+b);
		System.out.println("Sa: "+Sa);
		System.out.println("Sb: "+Sb);
		System.out.println(chi2);
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		GraphPlotter cont = new GraphPlotter(new double[][]{y}, new double[][]{x}, new double[][]{Sy}, new double[]{round(a, 5)}, new double[]{round(Sa, 5)}, new double[]{round(b,5)}, new double[]{round(Sb,5)}, new double[]{round(chi2, 3)}, 5, 100, 0, 0);
		frame.setContentPane(cont);
		frame.setBounds(100, 100, 1000, 1000);
		frame.setTitle("Graph");
		frame.setVisible(true);
		
		

	}
	public static double sq(double a)
	{
		return a*a;
		
	}
	//Definitely not optimised, but not really necessary for me
	public static double round(double a, int n)
	{
		return (int)(a*Math.pow(10.0, n)+0.5)/Math.pow(10.0, n);
		
	}
}
