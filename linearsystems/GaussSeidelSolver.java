package signalprocessing.linearsystems;

public class GaussSeidelSolver extends IterativeSolver implements PositiveDefiniteI {

	public GaussSeidelSolver(int numIterations, int dimension) { super(numIterations, dimension); }

	public void diagonalize(MatrixEquation equation, double[] x_k) { GaussSeidelSolver.iterate(equation.getMatrixAjk().getElements(), equation.getVectorBk(), x_k, numIterations); }

	public static void iterate(double[][] a_jk, double[] b_k, double[] x_k, int numIterations) {	

		int dimension = x_k.length;

		for(int i= 0; i < numIterations; i++) {
			for(int k = 0; k < dimension; k++) {

				x_k[k] = b_k[k];

				for(int j = 0; j < dimension; j++)
					if(j != k)
						x_k[k] -= a_jk[k][j] * x_k[j];

				x_k[k] /= a_jk[k][k];

			}

		}

	}

}


