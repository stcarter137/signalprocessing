package signalprocessing.partialdifferentialequations;

public class HyperbolicContextVisitor implements ContextVisitorI {

	public HyperbolicContextVisitor() {}

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params) { this.calculateParams(resolutionContext, t, params); }

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params) { this.calculateParams(resolutionContext, t, params); }

	protected void calculateParams(ResolutionContext resolutionContext, double t, Object[] params) {

		HyperbolicPDE equation = (HyperbolicPDE)resolutionContext.getEquation();

		int n_spatialCells = resolutionContext.getNSpatialCells();

		double[] omega = equation.getOmega();
		double[] rho = equation.getRho();

		double[] h_k = (double[])params[0];
		double[] s_k = (double[])params[1];

		for(int k = 1; k < omega.length; k++) {

			h_k[k] = omega[k] / (n_spatialCells );//+ 1);
			s_k[k] = rho[k] * Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) / Math.pow(h_k[k], 2);


		}

	}

}