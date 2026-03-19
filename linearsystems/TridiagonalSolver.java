package signalprocessing.linearsystems;

abstract public class TridiagonalSolver extends AbstractSolver implements TridiagonalI {

	public TridiagonalSolver(int jmin, int jmax) { super(jmax - jmin + 1); }

	public void solve(LinearEquation equation, double[] x_k) { diagonalize((TridiagonalEquation)equation, x_k); }

	abstract public void diagonalize(TridiagonalEquation equation, double[] x_k);

}
