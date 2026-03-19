package signalprocessing.ordinarydifferentialequations;

public class HigherOrderODE extends ODESystem {

	public HigherOrderODE(ODESystemSolver solver, NIntegrationMappingI imapping, double[] initialValues, double omega) { 

		super(solver, imapping, initialValues, omega); 

	} 

	public ODESystem getAssociatedODESystem() {

		AssociatedODESystemMapping systemMapping = new AssociatedODESystemMapping();

		int order = this.initialValues.length;

		double[] initialValues = new double[order];

		for(int k = 0; k < initialValues.length; k++)
			initialValues[k] = this.initialValues[k];

		return new ODESystem(this.solver, systemMapping, initialValues, this.omega);

	} 

	public void solution(double[] x_k, double t_i, double t) {

		int order = initialValues.length;

		ODESystem associatedSystem = getAssociatedODESystem();

		double[][] x_jk = new double[order][x_k.length];

		x_jk[0] = x_k;

		for(int k = 1; k < order; k++)
			x_jk[k] = new double[x_k.length];

		associatedSystem.solution(x_jk, t_i, t);

	}

	protected class AssociatedODESystemMapping implements NIntegrationMappingI {

		protected AssociatedODESystemMapping() {}

		public double[] imap(double t, double[] x_k) {
			
			int order = initialValues.length;

			double[] y_k = new double[order];

			for(int k = 0; k < order - 1; k++)
				y_k[k] = x_k[k + 1];

			NIntegrationMappingI outerMapping = getIMapping();
			y_k[order - 1] = outerMapping.imap(t, x_k)[0];

			return y_k;

		}

		public double[] imap(double[] x_k) { throw new RuntimeException(); }

	}

}


