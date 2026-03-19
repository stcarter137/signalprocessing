package signalprocessing.ordinarydifferentialequations;

public class ODESystem {

	protected double omega;
	
	protected double[] initialValues;

	protected NIntegrationMappingI imapping;

	protected ODESystemSolver solver;

	public ODESystem(ODESystemSolver solver, NIntegrationMappingI imapping, double[] initialValues, double omega) {

		this.solver = solver;

		this.imapping = imapping;
		
		this.initialValues = initialValues;

		this.omega = omega;

	}

	public void solution(double[][] x_jk, double t_i, double t) { 

		solver.solve(this, t_i, x_jk);

	}

	public double getOmega() { return this.omega; }

	public double[] getInitialValues() { return this.initialValues; }

	public ODESystemSolver getSolver() { return this.solver; }

	public NIntegrationMappingI getIMapping() { return this.imapping; }

	public void setOmega(double omega) { this.omega = omega; }

	public void setInitialValues(double[] initialValues) { this.initialValues = initialValues; }

	public void setSolver(ODESystemSolver solver) { this.solver = solver; }

}