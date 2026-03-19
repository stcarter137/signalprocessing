package signalprocessing.computationalstatistics;

import signalprocessing.matrixanalysis.SymmetricDecompositionSolver;
import signalprocessing.matrixanalysis.QREigenShiftedEncoder;

public class PrincipalComponentAnalysis {

	protected double[][] s_jk;
	protected double[][] v_jk;

	public PrincipalComponentAnalysis() {}

	public void principalComponents(double[][] cov_jk) {

		int dim = cov_jk.length;

		this.s_jk = new double[dim][dim];
		this.v_jk = new double[dim][dim];

		SymmetricDecompositionSolver solver = new SymmetricDecompositionSolver(new QREigenShiftedEncoder());

		solver.solve(new Object[] {cov_jk, new double[dim][dim] , v_jk });

		for(int k = 0; k < dim; k++)
			s_jk[k] = cov_jk[k];	

	}

	public double[][] getPrincipalEigenvalueMatrix() { return s_jk; }

	public double[][] getPrincipalAxesMatrix() { return v_jk; }


}