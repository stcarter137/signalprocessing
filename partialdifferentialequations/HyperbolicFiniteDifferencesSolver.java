package signalprocessing.partialdifferentialequations;

public class HyperbolicFiniteDifferencesSolver extends HyperbolicPDESolver implements FiniteDifferencesSolvableI {

	public HyperbolicFiniteDifferencesSolver() { super(); }

	public void solve(PartialDifferentialEquation equation, double[] x_k, double t) { finiteDifferences(equation, new Object[]{x_k, new double[x_k.length], new double[x_k.length]}, t); }

	public void finiteDifferences(PartialDifferentialEquation equation, Object[] params, double t) {

		HyperbolicPDE hyperbolicEquation = (HyperbolicPDE)equation;

		PhysicalSource.SourceMapI sourceMap = hyperbolicEquation.getSourceMap();

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];
		double[] v_k = (double[])params[2];

		ResolutionContext resolutionContext = createResolutionContext(equation, x_k, t);

		int n_spatialCells = resolutionContext.getNSpatialCells();
		int n_timeCells = resolutionContext.getNTimeCells();

		double[] h_k = new double[hyperbolicEquation.omega.length];
		double[] s_k = new double[hyperbolicEquation.omega.length];

		resolutionContext.accept(new HyperbolicContextVisitor(), t, new Object[]{h_k, s_k});

		for(int j = 0; j < u_k.length; j++)
			u_k[j] = hyperbolicEquation.initialFunction[j];

		//for(int j = 0; j <  u_k.length; j++) 
		//	u_k[j] = sourceMap.map(resolutionContext.fetchCoordinates(j), 0);

		for(int j = 0; j < v_k.length; j++)
			v_k[j] = u_k[j] - PartialDifferentialEquationSolver.DELTA_TIME * equation.initialPartialT[j];

		//double[] w_k = new double[x_k.length];

		//for(int j = 0; j <  u_k.length; j++) {
		//	double p = sourceMap.map(resolutionContext.fetchCoordinates(j), 0);
		//	u_k[j] = p;

		//}

		for(int m = 0; m < n_timeCells; m++)  {

			//f(sourceMap != null)
			//	for(int j = 0; j <  w_k.length; j++) 
			//		w_k[j] = sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME);

			for(int j = 0; j < x_k.length; j++)
				x_k[j] = 2.0 * (1 - java.util.Arrays.stream(s_k).skip(1).sum()) * u_k[j];	

			for(int j = 0; j < x_k.length; j++)
				HyperbolicFiniteDifferencesSolver.convolutionIteration(hyperbolicEquation, x_k, u_k, s_k, 0, j, n_spatialCells, equation.omega.length - 1);
			
			for(int j = 0; j <  x_k.length; j++)
				x_k[j] -= (v_k[j]+ Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) *  sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME));

			//if(sourceMap != null)
			//	for(int j = 0; j <  x_k.length; j++) 
			//		x_k[j] -= Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) * sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME);

			resolutionContext.accept(new NeumannBoundaryContextVisitor(), t, new Object[] {x_k, u_k, s_k});

			for(int j = 0; j < v_k.length; j++)
				v_k[j] = u_k[j];//(u_k[j] + Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) * w_k[j]);

			for(int j = 0; j < u_k.length;j++)
				u_k[j] = x_k[j];

			//for(int j = 0; j < w_k.length; j++) 
			//	w_k[j] = Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) * sourceMap.map(resolutionContext.fetchCoordinates(j), 0);


		}

	}

	protected static void convolutionIteration(HyperbolicPDE equation, double[] x_k, double[] u_k, double[] s_k, int m, int j, int n_spatialCells, int dimension) {

		int block_n = (int)Math.pow(n_spatialCells, dimension - 1);

		int blockIndex_j =  j / block_n;
		int subBlockIndex_j = j % block_n;

		if(blockIndex_j > 0)
			x_k[m + j] += u_k[m + (blockIndex_j - 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(blockIndex_j < n_spatialCells - 1)
			x_k[m + j] += u_k[m + (blockIndex_j + 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(dimension > 1)
			HyperbolicFiniteDifferencesSolver.convolutionIteration(equation, x_k, u_k, s_k, m + blockIndex_j * block_n, subBlockIndex_j, n_spatialCells, dimension - 1);

	}

}