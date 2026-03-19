package signalprocessing.linearsystems;

public class LTriangleSolver extends DirectMatrixSolver {

	public LTriangleSolver(int dimension) { super(dimension); }

	public void diagonalize(MatrixEquation equation, double[] x_k) { LTriangleSolver.diagonalize(equation.getMatrixAjk().getElements(), equation.getVectorBk(), x_k); }

	public static void diagonalize(double[][] a_jk, double[] b_k, double[] x_k) {

		int dimension = x_k.length;

		for(int k = 0; k < dimension; k++) {

			x_k[k] = b_k[k];
			
			for(int j = 0; j < k; j++)
				x_k[k] -= (a_jk[k][j] * x_k[j]);
			x_k[k] /= a_jk[k][k];

		}

	}

}