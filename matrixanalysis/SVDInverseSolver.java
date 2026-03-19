package signalprocessing.matrixanalysis;

import signalprocessing.matrixanalysis.EigenDecompositionSolver;
import signalprocessing.matrixanalysis.Matrix;

public class SVDInverseSolver extends AbstractInverseSolver{

	protected EigenDecompositionSolver eigenSolver;

	public SVDInverseSolver(EigenDecompositionSolver eigenSolver) { this.eigenSolver = eigenSolver; }

	public void solve(double[][] a_jk, double[][] q_jk) {

		double[][] u_jk = new double[a_jk.length][a_jk[0].length];
		double[][] v_jk = new double[a_jk.length][a_jk[0].length];

		//SymmetricDecompositionSolver solver = new SymmetricDecompositionSolver(new QREigenShiftedEncoder());

		eigenSolver.solve(new Object[] {a_jk, u_jk , v_jk });

		for(int k = 0; k < a_jk.length; k++ )
			a_jk[k][k] = 1.0 / a_jk[k][k];	

		double[][]  p_jk = new double[a_jk.length][a_jk[0].length];

		Matrix.multiply(a_jk, v_jk,  p_jk);
		Matrix.multiply(u_jk, p_jk,  q_jk);

	}

}