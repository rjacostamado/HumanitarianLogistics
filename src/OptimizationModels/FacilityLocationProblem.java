package OptimizationModels;
import ilog.concert.*;
import ilog.cplex.*;
public class FacilityLocationProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 5;
		int b = 10;
		int m = 300;
		int n = 50;
		flp(a, b, m, n);

	}
	
	public static void flp(int a, int b, int m, int n) {
		try {
			
			/*
			 * Decision variables definition.  x variables are first defined and then the y
			 * variables.  Recall that the latter are binary variables while the first variables
			 * are positive variables.
			 */
			
			Double[][] c = new Double[m][n];
			Double[] f = new Double[n];
			for(int i = 0; i < m; i++)
			{
				for(int j = 0; j < n; j++)
				{
					c[i][j] = a + Math.random() * (b - a);
					f[j] = 100 * a + Math.random() * 10000 * (b - a);
				}
			}
			
			c[1][1] = (double) 5;
			c[2][1] = (double) 10;
			
			IloCplex flp = new IloCplex();
			IloNumVar[][] x = new IloNumVar[m][n];
			IloIntVar[] y = new IloIntVar[n];
			for(int i = 0; i < m; i++)
			{
				for(int j = 0; j < n; j++)
				{
					x[i][j] = flp.numVar(0, Double.MAX_VALUE);
					y[j] = flp.intVar(0, 1);
				}
			}
			
			/*
			 * declares objective function and constraints
			 */
			IloLinearNumExpr objectiveFunction = flp.linearNumExpr();
			IloLinearNumExpr[] constraintsOne = new IloLinearNumExpr[m];
			IloLinearNumExpr[] constraintsTwo = new IloLinearNumExpr[n];
			/*
			 * defines objective function and constraints
			 */
			for(int i = 0; i < m; i++)
			{
				constraintsOne[i] = flp.linearNumExpr();
				for(int j = 0; j < n; j++)
				{
					constraintsOne[i].addTerm(1, x[i][j]);
				}
			}
			
			for(int j = 0; j < n; j++)
			{
				constraintsTwo[j] = flp.linearNumExpr();
				for(int i = 0; i < m; i++)
				{
					constraintsTwo[j].addTerm(1, x[i][j]);
				}
			}
			
			for(int i = 0; i < m; i++)
			{
				flp.addEq(constraintsOne[i], 1);
			}
			for(int j = 0; j < n; j++)
			{
				flp.addLe(constraintsTwo[j], flp.prod(m, y[j]));
			}
			
			/*
			 * defines objective function
			 */
			for(int i = 0; i < m; i++)
			{
				for(int j = 0; j < n; j++)
				{
					objectiveFunction.addTerm(c[i][j], x[i][j]);
					objectiveFunction.addTerm(f[j], y[j]);
				}
			}
			flp.addMinimize(objectiveFunction);
			System.out.println(flp.solve());
			for(int i = 0; i < m; i++)
			{
				for(int j = 0; j < n; j++)
				{
					if(flp.getValue(x[i][j])> 0)
					{
						System.out.println("x[" + i + "][" + j + "] = " + flp.getValue(x[i][j]));
					}
				}
			}
			for(int j = 0; j < n; j++)
			{
				if(flp.getValue(y[j]) > 0)
				{
					System.out.println("y[" + j + "] = " + flp.getValue(y[j]));	
				}
			}
			System.out.println("The objective function value is: " + flp.getValue(objectiveFunction));
			
			/*
			System.out.println("the parameters used for the model were");
			for(int i = 0; i < m; i++)
			{
				for(int j = 0; j < n; j++)
				{
					System.out.println("costo de distribuir hasta cliente " + i + " desde bodega " + j + " es igual a " + c[i][j]);
				}
			}
			
			for(int j = 0; j < n; j++)
			{
				System.out.println("costo de abrir bodega[" + j + "] = " + f[j]);
			}
			*/	

		} catch (IloException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
