package signalprocessing.ordinarydifferentialequations;

import signalprocessing.integralcalculus.IntegrationMappingI;

public class CoupledSystemSolver {

	public static final double DELTA_TIME = .001;

	public CoupledSystemSolver() {}

	public void solve(CoupledSystem system, double[] x_k, double[] r_k) { finiteDifferences(system, new Object[] {x_k, new double[x_k.length] }, r_k); }

	public void finiteDifferences(CoupledSystem system, Object[] params, double[] r_k) {

		IntegrationMappingI imapping = system.getIMapping();

		double[] u1_k = (double[])params[0];
		double[] u2_k = (double[])params[1];

		int width = (int)(r_k[0] / CoupledSystemSolver.DELTA_TIME) + 1;
		int height = (int)(r_k[1] / CoupledSystemSolver.DELTA_TIME) + 1;

		for(int k = 0; k < height; k++)
			integrationMapDifferences(imapping, k, r_k[0], u2_k);

		for(int j = 0; j < width; j++)
			gridMapDifferences(u2_k, j, r_k[1], u1_k);

	}

	protected void integrationMapDifferences(IntegrationMappingI imapping, int k, double x, double[] u2_k) {

		int width = (int)(x / CoupledSystemSolver.DELTA_TIME) + 1;

		double[] x_k = new double[width];

		for(int j = 1; j < x_k.length; j++)
			x_k[j] = x_k[j - 1] + CoupledSystemSolver.DELTA_TIME * imapping.imap(new double[] { (j - 1) * CoupledSystemSolver.DELTA_TIME, k * CoupledSystemSolver.DELTA_TIME } );

		System.arraycopy(x_k, 0, u2_k, k * x_k.length, x_k.length);
	
	}

	protected void gridMapDifferences(double[] u2_k, int j, double y, double[] u1_k) {

		int height = (int)(y / CoupledSystemSolver.DELTA_TIME) + 1;
		int width = (int)(u2_k.length / height);

		double[] z_k = new double[height];

		for(int k = 0; k < z_k.length; k++)
			z_k[k] = u2_k[width * k + j];

		double[] y_k = new double[height];

		for(int k = 1; k < y_k.length; k++)
			y_k[k] = y_k[k - 1] + CoupledSystemSolver.DELTA_TIME * z_k[k];

		for(int k = 0; k < y_k.length; k++)
			u1_k[width * k + j] = y_k[k];

	}
	
}
