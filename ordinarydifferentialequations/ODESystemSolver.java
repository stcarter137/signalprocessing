package signalprocessing.ordinarydifferentialequations;

abstract public class ODESystemSolver {

	public static final double DELTA_TIME = .000001;

	protected ODESystemSolver() {}

	abstract public void solve(ODESystem system, double t_i, double[][] x_jk);

}