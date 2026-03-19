package signalprocessing.ordinarydifferentialequations;

import signalprocessing.integralcalculus.IntegrationMappingI;

public class CoupledSystem {

	protected double[] initialData;

	protected CoupledSystemSolver solver;

	protected IntegrationMappingI imap;

	public CoupledSystem(CoupledSystemSolver solver, double[] initialData, IntegrationMappingI imap) {
											
		this.solver = solver;

		this.initialData = initialData;

		this.imap = imap;

	}

	public void solution(double[] x_k, double[] r_k) { solver.solve(this, x_k, r_k); }

	public double[] getInitialData() { return this.initialData; }

	public IntegrationMappingI getIMapping() { return this.imap; }

	public CoupledSystemSolver getSolver() { return this.solver; }

	public void setInitialData(double[] initialData) { this.initialData = initialData; }

	public void setIMapping(IntegrationMappingI imap) { this.imap = imap; }

	public void setSolver(CoupledSystemSolver solver) { this.solver = solver; }

}