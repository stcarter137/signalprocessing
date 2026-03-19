package signalprocessing.linearsystems;

import signalprocessing.matrixanalysis.Vector;

public class ForwardTridiagonalSolver extends TridiagonalSolver {

	public ForwardTridiagonalSolver(int jmin, int jmax) { super(jmin, jmax); }

	public void diagonalize(TridiagonalEquation tridiagonal, double[] x_k) {

		double[] a_k = tridiagonal.getVectorAk();
		double[] d_k = tridiagonal.getVectorDk();
		double[] c_k = tridiagonal.getVectorCk();
		double[] b_k = tridiagonal.getVectorBk();

		double[] _d_k = new double[d_k.length];
		double[] _b_k = new double[b_k.length];

		System.arraycopy(d_k, 0, _d_k, 0, _d_k.length);
		System.arraycopy(b_k, 0, _b_k, 0, _b_k.length);

		int jmin = tridiagonal.getJMin();
		int jmax = tridiagonal.getJMax();

		ForwardTridiagonalSolver.diagonalize(a_k, _d_k, c_k, _b_k, x_k, jmin, jmax);

	}

	public static void diagonalize(double[] a_k, double[] d_k, double[] c_k, double[] b_k, double[] x_k, int jmin, int jmax) {

		int dimension = jmax - jmin + 1;

		for(int k = jmax; k > jmin; k--) {
			d_k[k - 1] = d_k[k - 1] - (c_k[k - 1] / d_k[k]) * a_k[k - 1];
			b_k[k - 1] = b_k[k - 1] - (c_k[k - 1] / d_k[k]) * b_k[k];
		}

		x_k[jmin] = b_k[jmin] / d_k[jmin];

		for(int k = jmin + 1; k < jmin + dimension; k++)
			x_k[k] = (b_k[k] - (a_k[k - 1] * x_k[k - 1]))/ d_k[k];

	}

}