package signalprocessing.partialdifferentialequations;

public class DirichletBoundaryContextVisitor extends BoundaryContextVisitor {

	public DirichletBoundaryContextVisitor() { super(); }

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params) {}

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params) {

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];
		double[] s_k = (double[])params[2];
		double[] h_k = (double[])params[3];

		int n_spatialCells = resolutionContext.getNSpatialCells();
		int N = n_spatialCells * (n_spatialCells - 1);	

		for(int k = 0; k < n_spatialCells; k++) {

			int j = (k + 1) * n_spatialCells - 1;	

			x_k[j] -= ((j + .75) / (j + 0.25)) * s_k[1] * u_k[j - 1];
		
		}

		for(int k = 0; k < n_spatialCells; k++) 
			x_k[n_spatialCells * k] -= s_k[1] * u_k[n_spatialCells * k + 1];

		for(int k = 0; k < n_spatialCells - 1; k++) {

	 		double radialTermSigma = Math.pow((k + 0.25) * h_k[1], -2);
			
			x_k[k] += s_k[2] * radialTermSigma * u_k[N + k]; 
			x_k[N+k] += s_k[2] * radialTermSigma * u_k[k]; 			

		}

		//for(int k = 0; k < n_spatialCells; k++) 
		//	x_k[N + k]  = x_k[k];	

	}	

}