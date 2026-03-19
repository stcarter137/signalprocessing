package signalprocessing.linearsystems;

abstract public class DirectMatrixSolver extends AbstractSolver {

	protected DirectMatrixSolver(int dimension) { super(dimension); }

	abstract public void diagonalize(MatrixEquation equation, double[] x_k);

	public void solve(LinearEquation equation, double[] x_k) { diagonalize((MatrixEquation)equation, x_k); }

}