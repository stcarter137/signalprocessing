package signalprocessing.ordinarydifferentialequations;

import signalprocessing.matrixanalysis.Matrix;

public class RungeKuttaSystemSolver extends ODESystemSolver {

	public RungeKuttaSystemSolver() {}

	public void solve(ODESystem system, double t_i, double[][] x_jk) {

		for(int m = 0; m < x_jk.length; m++) 
			x_jk[m][0] = system.initialValues[m];

		double t = t_i;

		double h = ODESystemSolver.DELTA_TIME;

		for(int k = 1; k < x_jk[0].length; k++ ) {

			t += h;

			double[][] F_jk = new double[4][x_jk.length];
			double[][] y_jk = new double[4][x_jk.length]; 

			NIntegrationMappingI imapping = system.getIMapping();

			for(int m = 0; m < x_jk.length; m++)
				y_jk[0][m] = x_jk[m][k - 1];

			F_jk[0] = imapping.imap(t, y_jk[0]);
			multiply(F_jk[0], h);

			for(int m = 0; m < x_jk.length; m++)
				y_jk[1][m] = x_jk[m][k - 1] + .5 * F_jk[0][m];

			F_jk[1] = imapping.imap(t + .5 * h, y_jk[1]);
				multiply(F_jk[1], h);

			for(int m = 0; m < x_jk.length; m++)
				y_jk[2][m] = x_jk[m][k - 1] + .5 * F_jk[1][m];

			F_jk[2] = imapping.imap(t + .5 * h, y_jk[2]);
			multiply(F_jk[2], h);

			for(int m = 0; m < x_jk.length; m++)
				y_jk[3][m] = x_jk[m][k - 1] + F_jk[2][m];

			F_jk[3] = imapping.imap(t + h, y_jk[3]);
			multiply(F_jk[3], h);;	

			for(int m = 0; m < x_jk.length; m++)
				x_jk[m][k] = x_jk[m][k - 1] + (F_jk[0][m] + 2 * F_jk[1][m] + 2 * F_jk[2][m] + F_jk[3][m]) / 6.0;

		}

	}

	protected void multiply(double[] x_k, double h) { for(int m = 0; m < x_k.length; m++) { x_k[m] *= h; } }

}