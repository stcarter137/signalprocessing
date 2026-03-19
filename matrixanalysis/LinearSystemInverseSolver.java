package signalprocessing.matrixanalysis;

import signalprocessing.linearsystems.AbstractSolver;
import signalprocessing.linearsystems.MatrixEquation;
import signalprocessing.matrixanalysis.Matrix;

public class LinearSystemInverseSolver extends AbstractInverseSolver {

	protected AbstractSolver linearSystemSolver;

	public LinearSystemInverseSolver(AbstractSolver linearSystemSolver) { 

		this.linearSystemSolver = linearSystemSolver; 

	}

	public void solve(double[][] a_jk, double[][] q_jk) {

/*
		double det = Matrix.determinant(a_jk);

		q_jk[0][0] = a_jk[1][1] / det;
		q_jk[1][1] = a_jk[0][0] / det;

		q_jk[0][1] = -a_jk[1][0] / det;
		q_jk[1][0] = -a_jk[0][1] / det;
*/


		for(int k = 0; k < a_jk.length; k++) {

			double[] e_k = Matrix.canonicalBasisVector(a_jk, k);

			MatrixEquation currentEquation = new MatrixEquation(linearSystemSolver, a_jk, e_k);

			currentEquation.solution(q_jk[k]);

		}

		Matrix.transpose(q_jk);

	}

	public AbstractSolver getLinearSystemSolver() { return this.linearSystemSolver; }

	public void setLinearSystemSolver(AbstractSolver linearSystemSolver) { this.linearSystemSolver = linearSystemSolver; }

}