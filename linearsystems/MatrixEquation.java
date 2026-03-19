package signalprocessing.linearsystems;

import signalprocessing.matrixanalysis.Matrix;
import signalprocessing.matrixanalysis.Vector;

public class MatrixEquation extends LinearEquation {

	protected Matrix a_jk = null;

	protected double[] b_k = null;

	//protected AbstractSolver solver;

	public MatrixEquation(AbstractSolver solver, double[][] a_jk, double[] b_k) {

		super(solver);

		this.a_jk = new Matrix(a_jk.length, a_jk[0].length);
		this.b_k = new double[b_k.length];

		for(int k = 0; k < a_jk.length; k++)
			System.arraycopy(a_jk[k], 0, this.a_jk.getElements()[k], 0, a_jk[k].length);
		
		System.arraycopy(b_k, 0, this.b_k, 0, b_k.length);

	}

	protected MatrixEquation(AbstractSolver solver) {

		this(solver, new double[solver.getDimension()][solver.getDimension()], new double[solver.getDimension()]);

	}

	public MatrixEquation(DirectMatrixSolver solver) { this((AbstractSolver)solver); }

	public MatrixEquation(IterativeSolver solver) { this((AbstractSolver)solver); }

	public void residual(double[] x_k, double[] r_k) {

		a_jk.multiply(x_k, r_k);

		for(int k = 0; k < r_k.length; k++)
			r_k[k] = b_k[k] - r_k[k];

	}

	public void setMatrixAjk(Matrix a_jk) { this.a_jk = a_jk; }

	public void setVectorBk(double[] b_k) { this.b_k = b_k; }

	public Matrix getMatrixAjk() { return a_jk; }

	public double[] getVectorBk() { return b_k; }

}










