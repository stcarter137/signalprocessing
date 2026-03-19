package signalprocessing.matrixanalysis;

public class SymmetricDecompositionSolver extends EigenDecompositionSolver {

	public SymmetricDecompositionSolver(SimilarityEigenEncoder encoder) { super(encoder); }

	public void solve(Object[] components) {

		encoder.encode(components);

		double[][] a_jk = (double[][])components[0];
		double[][] u_jk = (double[][])components[1];
		double[][] v_jk = (double[][])components[2];

		Matrix.transpose(u_jk, v_jk);

		double[][] c_jk = new double[a_jk.length][a_jk.length];
		double[][] d_jk = new double[a_jk.length][a_jk.length];

		Matrix.multiply(u_jk, a_jk, c_jk);
		Matrix.multiply(c_jk, v_jk, d_jk);

/*
		for(int j = 0; j < d_jk.length; j++) {

			for(int k = 0; k < d_jk.length; k++)
				System.out.print(d_jk[j][k] + "  ");

			System.out.println();

		}

		System.out.println();
		System.out.println();
*/

	}

}

