package signalprocessing.ordinarydifferentialequations;

public class FirstOrderODE extends ODESystem {

	public FirstOrderODE(ODESystemSolver solver, NIntegrationMappingI imapping, double[] initialValues, double omega) { super(solver, imapping, initialValues, omega); } 

	public void solution(double[] x_k, double t_i, double t) {

		double[][] w_k = new double[][] {x_k};

		super.solution(w_k, t_i, t);

	}

}