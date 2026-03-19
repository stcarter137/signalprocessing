package signalprocessing.linearsystems;

public class JacobiSolver extends IterativeSolver implements PositiveDefiniteI {

	public JacobiSolver(int numIterations, int dimension) { super(numIterations, dimension); }

	public void diagonalize(MatrixEquation equation, double[] x_k) { JacobiSolver.iterate(equation.getMatrixAjk().getElements(), equation.getVectorBk(), x_k, numIterations); }

	public static void iterate(double[][] a_jk, double[] b_k, double[] x_k, int numIterations) {

		int dimension = x_k.length;

		double[] u_k = null;

		for(int i= 0; i < numIterations ; i++) {

			u_k = new double[dimension];

			for(int k = 0; k < dimension; k++) {

				u_k[k] = b_k[k];

				for(int j = 0; j < dimension; j++)
					if(j != k)
						u_k[k] -= a_jk[k][j] * x_k[j];
				
				u_k[k] /= a_jk[k][k];

			}

			System.arraycopy(u_k, 0, x_k, 0, dimension);

		}

	}

}