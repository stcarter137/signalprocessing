package signalprocessing.matrixanalysis;

import signalprocessing.linearsystems.GaussSeidelSolver;
import signalprocessing.linearsystems.CholeskyFactorizationSolver;

abstract public class AbstractInverseSolver {

	public static final int GAUSS_SEIDEL_INVERSE_SOLVE = 0xA00000;

	public static final int CHOLESKY_FACTORIZATION_SOLVE = 0xB00000;

	public static final int ORTHOGONAL_FACTORIZATION_SOLVE = 0xC00000;

	protected AbstractInverseSolver() {}

	abstract public void solve(double[][] a_jk, double[][] q_jk);

	public static AbstractInverseSolver getInverseSolverInstance(int dim, int key) {

		AbstractInverseSolver solver = null;

		switch(key) {

			case AbstractInverseSolver.GAUSS_SEIDEL_INVERSE_SOLVE : solver = new LinearSystemInverseSolver(new GaussSeidelSolver(dim, 20));

			case AbstractInverseSolver.CHOLESKY_FACTORIZATION_SOLVE : solver = new LinearSystemInverseSolver(new CholeskyFactorizationSolver(dim));

			case AbstractInverseSolver.ORTHOGONAL_FACTORIZATION_SOLVE : solver = new SVDInverseSolver(new SymmetricDecompositionSolver(new QREigenShiftedEncoder()));

		}

			//	System.out.println(solver);

		return solver;

	}

}