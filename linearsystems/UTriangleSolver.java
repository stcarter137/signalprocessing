package signalprocessing.linearsystems;

public class UTriangleSolver extends DirectMatrixSolver {

	public UTriangleSolver(int dimension) { super(dimension); }

	public void diagonalize(MatrixEquation equation, double[] x_k) { UTriangleSolver.diagonalize(equation.getMatrixAjk().getElements(), equation.getVectorBk(), x_k); }

	public static void diagonalize(double[][] a_jk, double[] b_k, double[] x_k) {

		int dimension = x_k.length;

		for(int k = 0; k < dimension; k++) {

			x_k[dimension - (k + 1)] = b_k[dimension - (k + 1)];

			for(int j = 0; j < k; j++)
				x_k[dimension - (k + 1)] -= (a_jk[dimension - (k + 1)][dimension - k + j] * x_k[dimension - k + j]);

			x_k[dimension - (k + 1)] /= a_jk[dimension - (k + 1)][dimension - (k + 1)];

		}

	}

}