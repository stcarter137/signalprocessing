package signalprocessing.partialdifferentialequations;

public class ParabolicFiniteDifferencesSolver extends ParabolicPDESolver implements FiniteDifferencesSolvableI {

	public static final int GAUSS_SEIDEL_ITERATIONS = 20;

	public ParabolicFiniteDifferencesSolver() { super(); }

	public void solve(PartialDifferentialEquation equation, double[] x_k, double t) { finiteDifferences(equation, new Object[]{x_k, new double[x_k.length]}, t); }

	public void finiteDifferences(PartialDifferentialEquation equation, Object[] params, double t) {

		ParabolicPDE parabolicEquation = (ParabolicPDE)equation;

		double[] x_k = (double[])params[0];
		double[] v_k = (double[])params[1];

		PhysicalSource.SourceMapI sourceMap = parabolicEquation.getSourceMap();

		for(int j = 0; j < x_k.length; j++)
			x_k[j] = parabolicEquation.initialFunction[j];

		ResolutionContext resolutionContext = createResolutionContext(equation, x_k, t);

		int n_spatialCells = resolutionContext.getNSpatialCells();
		int n_timeCells = resolutionContext.getNTimeCells();

		double[] h_k = new double[equation.omega.length];
		double[] s_k = new double[equation.omega.length];

		resolutionContext.accept(new ParabolicContextVisitor(), t, new Object[]{h_k, s_k});

		for(int m = 0; m < n_timeCells; m++)  {

			for(int j = 0; j < v_k.length; j++)
				v_k[j] = x_k[j];

			if(sourceMap != null)
				for(int j = 0; j <  x_k.length; j++)
					v_k[j] += PartialDifferentialEquationSolver.DELTA_TIME * sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME);

			for(int j = 0; j < GAUSS_SEIDEL_ITERATIONS; j++)
				ParabolicFiniteDifferencesSolver.gaussSeidelIteration(parabolicEquation, x_k, v_k, s_k, n_spatialCells, equation.omega.length - 1);

			resolutionContext.accept(new DirichletBoundaryContextVisitor(), t, new Object[] {x_k, v_k, s_k});

		}

	}

	protected static void gaussSeidelIteration(ParabolicPDE equation, double[] x_k, double[] v_k, double[] s_k, int n_spatialCells, int dimension) {

		for(int j = 0; j < x_k.length; j++) {

			x_k[j] = v_k[j];

			ParabolicFiniteDifferencesSolver.gaussSeidelUpdate(equation, x_k, v_k, s_k, 0, j, n_spatialCells, dimension);

			x_k[j] /= 2 * java.util.Arrays.stream(s_k).skip(1).sum() + 1;

		}

	}

	protected static void gaussSeidelUpdate(ParabolicPDE equation, double[] x_k, double[] v_k, double[] s_k, int m, int j, int n_spatialCells, int dimension) {

		int block_n = (int)Math.pow(n_spatialCells, dimension - 1);

		int blockIndex_j =  j / block_n;
		int subBlockIndex_j = j % block_n;

		if(blockIndex_j > 0)
			x_k[m + j] += x_k[m + (blockIndex_j - 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(blockIndex_j < n_spatialCells - 1)
			x_k[m + j] += x_k[m + (blockIndex_j + 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		if(dimension > 1)
			ParabolicFiniteDifferencesSolver.gaussSeidelUpdate(equation, x_k, v_k, s_k, m + blockIndex_j * block_n, subBlockIndex_j, n_spatialCells, dimension - 1);

	}

}









