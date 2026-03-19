package signalprocessing.linearsystems;

abstract public class AbstractSolver {

	protected int dimension;

	protected AbstractSolver(int dimension) { this.dimension = dimension; }

	abstract public void solve(LinearEquation equation, double[] x_k);

	public int getDimension() { return dimension; }

	public void setDimension(int dimension) { this.dimension = dimension; }

}