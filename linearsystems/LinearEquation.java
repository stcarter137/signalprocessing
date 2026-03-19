package signalprocessing.linearsystems;

import signalprocessing.matrixanalysis.Vector;

abstract public class LinearEquation {

	protected AbstractSolver solver;

	protected LinearEquation() {}

	protected LinearEquation(AbstractSolver solver) { this.solver = solver; }

	public void solution(double[] x_k) { solver.solve(this, x_k); }

	abstract public void residual(double[] x_k, double[] r_k);

	public AbstractSolver getSolver() { return this.solver; }

	public void setSolver(AbstractSolver solver) { this.solver = solver; }

}










