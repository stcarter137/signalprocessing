package signalprocessing.linearsystems;

//import signalprocessing.data.Matrix;
//import signalprocessing.data.Vector;

public class CholeskyFactorizationSolver extends DirectMatrixSolver implements PositiveDefiniteI {

	public CholeskyFactorizationSolver(int dimension) { super(dimension); }

	public void diagonalize(MatrixEquation equation, double[] x_k) {

		double[][] p_jk = new double[x_k.length][x_k.length];
		double[][] q_jk = new double[x_k.length][x_k.length];

		CholeskyFactorizationSolver.factorize(equation.getMatrixAjk().getElements(), p_jk);

		double[] z_k = new double[x_k.length];

		LTriangleSolver.diagonalize(p_jk, equation.getVectorBk(), z_k);

		for(int j = 0; j < q_jk.length; j++)
			for(int k = 0; k < q_jk[0].length; k++)
				q_jk[j][k] = p_jk[k][j];

		UTriangleSolver.diagonalize(q_jk, z_k, x_k);

	}

	public static void factorize(double[][] a_jk, double[][] p_jk) {

		for(int k = 0; k < p_jk.length; k++) {

			p_jk[k][k] = a_jk[k][k];

			for(int j = 0; j < k; j++)
				p_jk[k][k] -= Math.pow(p_jk[k][j], 2);

			p_jk[k][k] = Math.sqrt(p_jk[k][k]);

			for(int j = k + 1; j < p_jk.length; j++) {

				p_jk[j][k] = a_jk[j][k];

				for(int m = 0; m < k; m++)
					p_jk[j][k] -= p_jk[j][m] * p_jk[k][m];

				p_jk[j][k] /= p_jk[k][k];

			}

		}

	}

}