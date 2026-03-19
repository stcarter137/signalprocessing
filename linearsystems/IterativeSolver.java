package signalprocessing.linearsystems;

abstract public class IterativeSolver extends AbstractSolver {

	protected int numIterations;

	protected IterativeSolver(int numIterations, int dimension) {

		super(dimension);

		this.numIterations = numIterations;

	}

	abstract public void diagonalize(MatrixEquation equation, double[] x_k);

	public void solve(LinearEquation equation, double[] x_k) { diagonalize((MatrixEquation)equation, x_k); }

	public int getNumIterations() { return numIterations; }

	public void setNumIterations() { this.numIterations = numIterations; }


}