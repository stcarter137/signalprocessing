package signalprocessing.matrixanalysis;

abstract public class EigenDecompositionSolver {

	protected EigenEncoderI encoder;

	protected EigenDecompositionSolver(EigenEncoderI encoder) { this.encoder = encoder; }

	abstract public void solve(Object[] components);

}