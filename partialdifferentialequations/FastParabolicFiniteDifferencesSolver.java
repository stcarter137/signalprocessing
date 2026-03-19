package signalprocessing.partialdifferentialequations;

public class FastParabolicFiniteDifferencesSolver extends ParabolicPDESolver implements FiniteDifferencesSolvableI {

	public FastParabolicFiniteDifferencesSolver() { super(); }

	public void solve(PartialDifferentialEquation equation, double[] x_k, double t) { finiteDifferences(equation, new Object[]{x_k, new double[x_k.length]}, t);  }

	public void finiteDifferences(PartialDifferentialEquation equation, Object[] params, double t) {

		ParabolicPDE parabolicEquation = (ParabolicPDE)equation;

		PhysicalSource.SourceMapI sourceMap = parabolicEquation.getSourceMap();

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];

		ResolutionContext resolutionContext = createResolutionContext(equation, x_k, t);

		int n_spatialCells = resolutionContext.getNSpatialCells();
		int n_timeCells = resolutionContext.getNTimeCells();

		double[] h_k = new double[parabolicEquation.omega.length];
		double[] s_k = new double[parabolicEquation.omega.length];

		resolutionContext.accept(new ParabolicContextVisitor(), t, new Object[]{h_k, s_k});

		for(int j = 0; j < u_k.length; j++)
			u_k[j] = parabolicEquation.initialFunction[j];

		for(int m = 0; m < n_timeCells; m++)  {

			for(int j = 0; j < x_k.length; j++)
				x_k[j] = (1 - 2 * java.util.Arrays.stream(s_k).skip(1).sum()) * u_k[j];

			for(int j = 0; j < x_k.length; j++)
				FastParabolicFiniteDifferencesSolver.convolutionIteration(parabolicEquation, x_k, u_k, s_k, 0, j, n_spatialCells, equation.omega.length - 1);

			if(sourceMap != null)
				for(int j = 0; j <  x_k.length; j++)
					x_k[j] -= Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) * sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME);

			resolutionContext.accept(new DirichletBoundaryContextVisitor(), t, new Object[] {x_k, u_k, s_k});

			for(int j = 0; j < u_k.length;j++) 
				u_k[j] = x_k[j];

			}

	}

	protected static void convolutionIteration(ParabolicPDE equation, double[] x_k, double[] u_k, double[] s_k, int m, int j, int n_spatialCells, int dimension) {

		int block_n = (int)Math.pow(n_spatialCells, dimension - 1);

		int blockIndex_j =  j / block_n;
		int subBlockIndex_j = j % block_n;

		if(blockIndex_j > 0)
			x_k[m + j] += u_k[m + (blockIndex_j - 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(blockIndex_j < n_spatialCells - 1)
			x_k[m + j] += u_k[m + (blockIndex_j + 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(dimension > 1)
			FastParabolicFiniteDifferencesSolver.convolutionIteration(equation, x_k, u_k, s_k, m + blockIndex_j * block_n, subBlockIndex_j, n_spatialCells, dimension - 1);

	}


}