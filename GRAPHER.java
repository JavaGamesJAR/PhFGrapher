import javax.swing.JFrame;

//Given a set of points and error graph is plotted. No fitting curve
public class GRAPHER {

	public static void main(String[] args) 
	{
		double d[] = {20,25,30,35,40,45,50,55,60,65,67,70,75,80};
		
		double F[] = {1.63,1.61,1.63,1.61,1.59,1.57,1.54,1.5,1.44,1.37,1.32,1.28,1.15,0.95};
		double SF[] = {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		GraphPlotter cont = new GraphPlotter(new double[][]{F}, new double[][]{d}, new double[][]{SF}, new double[]{}, new double[]{}, new double[]{}, new double[]{}, new double[]{}, 5, 200, 0, 0);
		frame.setContentPane(cont);
		frame.setBounds(100, 100, 1000, 1000);
		frame.setTitle("Graph");
		frame.setVisible(true);
		
	}

}
