package signalprocessing.partialdifferentialequations;

public class NeumannBoundaryContextVisitor extends BoundaryContextVisitor {

	public NeumannBoundaryContextVisitor() { super(); }

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params) {

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];
		double[] s_k = (double[])params[2];

		int dimensionN = resolutionContext.getEquation().omega.length - 1;

		int n = (int)Math.pow(x_k.length, 1.0 / dimensionN);

		for(int k = 0; k < dimensionN; k++) {

			int[] boundary_0 = new int[dimensionN];
			int[] boundary_N = new int[dimensionN];

			boundary_N[k] = n - 1;

			recursiveBoundaryCorrection(resolutionContext, x_k, u_k, s_k, boundary_0, k, dimensionN, n);
			recursiveBoundaryCorrection(resolutionContext, x_k, u_k, s_k, boundary_N, k, dimensionN, n);

		}

	}

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params) {

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];
		double[] s_k = (double[])params[2];
		double[] h_k = (double[])params[3];

		int n_spatialCells = resolutionContext.getNSpatialCells();
		int N = n_spatialCells * (n_spatialCells - 1);	

		for(int k = 0; k < n_spatialCells; k++) {

			int j = (k + 1) * n_spatialCells - 1;	
			
			x_k[j] += ((j + .75) / (j + 0.25)) * s_k[1] * u_k[j - 1]; 

		}

		for(int k = 0; k < n_spatialCells; k++) 
			x_k[n_spatialCells * k] -= s_k[1] * u_k[n_spatialCells * k + 1];

		for(int k = 0; k < n_spatialCells; k++) {

	 		double radialTermSigma = Math.pow((k + 0.25) * h_k[1], -2);
			
			x_k[k] += s_k[2] * radialTermSigma * u_k[N + k]; 
			x_k[N+k] += s_k[2] * radialTermSigma * u_k[k]; 			

			//double mu = (x_k[k] + x_k[N + k]) / 2.0;

			//x_k[k] = mu;
			//x_k[N + k] = mu;

		}

		//for(int k = 0; k < n_spatialCells; k++) 
		//	x_k[N + k]  = x_k[k];	

	}

	protected void recursiveBoundaryCorrection(CartesianResolutionContext resolutionContext, double[] x_k, double[] u_k, double[] s_k, int[] boundaryIndices, int dimensionK, int dimensionN, int numCells) {

		x_k[resolutionContext.fetchIndex(boundaryIndices, dimensionN)] += u_k[resolutionContext.fetchIndex(boundaryIndices, dimensionN)] * s_k[dimensionK + 1];

		if(!boundaryStop(boundaryIndices, dimensionK, numCells) ) {

			fetchNextBoundaryCell(boundaryIndices, boundaryIndices.length - 1, dimensionK, numCells);

			recursiveBoundaryCorrection(resolutionContext, x_k, u_k, s_k, boundaryIndices, dimensionK, dimensionN, numCells);

		}

	}


}

