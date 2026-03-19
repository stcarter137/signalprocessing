package signalprocessing.partialdifferentialequations;

abstract public class PartialDifferentialEquationSolver {

	public static final double DELTA_TIME = .0008;
	//public static final double DELTA_TIME_2 = .01;	

	protected PartialDifferentialEquationSolver() {}

	abstract public void solve(PartialDifferentialEquation equation, double[] x_k, double t);

	public ResolutionContext createResolutionContext(PartialDifferentialEquation equation, double[] x_k, double t) {

		int n_spatialCells = (int)Math.pow(x_k.length, 1.0 / (equation.omega.length - 1));
		int n_timeCells = (int)(t / PartialDifferentialEquationSolver.DELTA_TIME);

		return new Polar2DResolutionContext(equation, n_spatialCells, n_timeCells);

	}

	//public ResolutionContext auxCreateResolutionContext(PartialDifferentialEquation equation, double[] x_k, double t) {

	//	int n_spatialCells = (int)Math.pow(x_k.length, 1.0 / (equation.omega.length - 1));
	//	int n_timeCells = (int)(t / PartialDifferentialEquationSolver.DELTA_TIME_2);

	//	return new CartesianResolutionContext(equation, n_spatialCells, n_timeCells);

	//}	

}	