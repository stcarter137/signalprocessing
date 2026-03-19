package signalprocessing.partialdifferentialequations;

public class ParabolicContextVisitor implements ContextVisitorI {

	public ParabolicContextVisitor() {}

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params) { this.calculateParams(resolutionContext, t, params); }

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params) { this.calculateParams(resolutionContext, t, params); }

	protected void calculateParams(ResolutionContext resolutionContext, double t, Object[] params) {

		ParabolicPDE equation = (ParabolicPDE)resolutionContext.getEquation();

		int n_spatialCells = resolutionContext.getNSpatialCells();

		double[] omega = equation.getOmega();
		double[] kappa = equation.getKappa();

		double[] h_k = (double[])params[0];
		double[] s_k = (double[])params[1];

		for(int k = 1; k < omega.length; k++) {

			h_k[k] = omega[k] / (n_spatialCells + 1);;
			s_k[k] = kappa[k] * PartialDifferentialEquationSolver.DELTA_TIME / Math.pow(h_k[k], 2);

		}

	}

}
