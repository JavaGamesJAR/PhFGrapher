import java.awt.*;
import java.awt.geom.*;

import javax.swing.JPanel;


public class GraphPlotter extends JPanel
{
	public GraphPlotter(double[][] py, double[][] px, double[][] Sy/*, double[][] Sx*/, double[] k, double[] Sk, double[] b, double[] Sb, double[] chi2, double sx, double sy, double x0, double y0)
	{
		this.py = py;
		this.px = px;
		this.Sy = Sy;
		//this.Sx = Sx;
		this.k = k;
		this.Sk = Sk;
		this.b = b;
		this.Sb = Sb;
		this.chi2 = chi2;
		this.sx = sx;
		this.sy = sy;
		this.x0 = x0;
		this.y0 = y0;
		
	}
	double[][] px, py, Sy/*, Sx*/;
	double[] k, b, chi2;
	double[] Sk, Sb;
	double sx, sy;
	double x0, y0;
	int marg = 60;
	
	protected void paintComponent(Graphics grf)
	{  
        //create instance of the Graphics to use its methods  
        super.paintComponent(grf);  
        Graphics2D graph = (Graphics2D)grf;  
          
        //Sets the value of a single preference for the rendering algorithms.  
        graph.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);  
          
        int width = getWidth();  
        int height = getHeight();  
          
        // draw graph  
        graph.draw(new Line2D.Double(marg, marg, marg, height-marg));  
        graph.draw(new Line2D.Double(marg, height-marg, width-marg, height-marg));  
        
        //draw grid
        for(int i = 0; i<11; i++)
        {
        	graph.drawLine(marg+100*i, 0, marg+100*i, 1000);
        	graph.drawLine(marg, getHeight()-marg-100*i, marg+getWidth(), getHeight()-marg-100*i);
        	
        }
        
        //Put values on axes
        for(int i = 1; i<10; i++)
        {
        	//x
        	graph.drawString(String.format("%.1f", i*25.0*4/sx+x0), marg+i*100, getHeight()-marg+10);
        	//y
        	graph.drawString(String.format("%.2f", i*25.0*4/sy+y0), marg-40, getHeight()-100*i-marg+10);
        	
        }
        graph.drawString(Integer.toString(0), marg-10, getHeight()-marg+10);

        graph.setStroke(new BasicStroke(5));
          
        //set points to the graph  
        
        for(int i=0; i<px.length; i++)
        {  
        	graph.setPaint(cols[i]);
        	for(int j = 0; j<px[i].length; j++)
        	{
        		double x1 = marg+sx*(px[i][j]-x0);  
                double y1 = height-marg-sy*(py[i][j]-y0);  
                //if(i==0)
                	graph.fill(new Ellipse2D.Double(x1-7, y1-7, 14, 14));
                /*else if(i==1)
                	graph.fill(new Rectangle2D.Double(x1-5, y1-5, 10, 10));
                else
                	graph.fill(new RoundRectangle2D.Double(x1-5, y1-5, 10, 10, 6, 6));*/

        		
        	}
             
        }  
        graph.setStroke(new BasicStroke(5));
        
        //draw fitting lines
        for(int i = 0; i<k.length; i++)
        {
        	graph.setPaint(cols[i]);
        	graph.drawLine(marg, (int)(height-marg-sy*(b[i]+k[i]*x0-y0)), marg+getWidth(), (int)(height-marg-sy*(b[i]+k[i]*x0-y0+k[i]*getWidth()/sx)));
        	
        }
        
        //For fitting curves (not necessarily lines)
        //If y = f(x)
        //y = height-marg+sy*y0-sy*f(i/sx)
        /*graph.setPaint(Color.RED);
        for(int i = 0; i<1000; i++)
        {
        	graph.drawLine((int)(marg+i), (int)(height-marg+sy*y0-sy*1.64*(1-0.0017*Math.exp(0.069*i/sx))),(int)(marg+(i+1)),(int)(height-marg+sy*y0-sy*1.64*(1-0.0017*Math.exp(0.069*(i+1)/sx))));
        	
        	
        }*/
        
        //Legend
        
        graph.setColor(Color.WHITE);
        graph.fill(new Rectangle2D.Double(marg, 0, 300, 200));
        graph.setColor(Color.BLACK);
        graph.drawLine(marg, 200, marg+300, 200);
        graph.drawLine(marg+300, 0, marg+300, 200);
        graph.drawLine(marg, 0, marg, 200);
        
        for(int i = 0; i<k.length; i++)
        {
        	graph.setColor(cols[i]);
        	graph.drawString("A="+k[i]+"\u00B1"+Sk[i]+"   B="+b[i]+"\u00B1"+Sb[i]+"   χ²="+chi2[i], marg+10, 10+15*i);
        	
        }
//draw errors
        
        for(int i = 0; i<px.length; i++)
        {
        	graph.setPaint(Color.BLACK);
        	graph.setStroke(new BasicStroke(2));
        	for(int j = 0; j<px[i].length; j++)
        	{
        		double x1 = marg+sx*(px[i][j]-x0);  
                double y1 = height-marg-sy*(py[i][j]-y0);  
        		
                graph.drawLine((int)x1, (int)(y1+sy*Sy[i][j]), (int)x1, (int)(y1-sy*Sy[i][j]));
                graph.drawLine((int)x1-5, (int)(y1+sy*Sy[i][j]), (int)x1+5, (int)(y1+sy*Sy[i][j]));
                graph.drawLine((int)x1-5, (int)(y1-sy*Sy[i][j]), (int)x1+5, (int)(y1-sy*Sy[i][j]));
                
                // x-alike errors. Not needed, yet are includeable
                
                /*double x2 = marg+sx*px[i][j];  
                double y2 = height-marg-sy*py[i][j];  
        		
                graph.drawLine((int)(x2-sx*Sx[i][j]), (int)(y2), (int)(x2+sx*Sx[i][j]), (int)y2);
                graph.drawLine((int)(x2-sx*Sx[i][j]), (int)(y2-5), (int)(x2-sx*Sx[i][j]), (int)(y2+5));
                graph.drawLine((int)(x2+sx*Sx[i][j]), (int)(y2-5), (int)(x2+sx*Sx[i][j]), (int)(y2+5));*/
        	}
        	
        }
        
	} 
	
	Color[] cols = new Color[]{Color.RED, Color.GREEN, Color.BLUE, Color.ORANGE, Color.CYAN};

}
