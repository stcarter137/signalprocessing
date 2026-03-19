package signalprocessing.partialdifferentialequations;

public class ParabolicPDE extends PartialDifferentialEquation {

	protected double[] kappa;

	public ParabolicPDE( ParabolicPDESolver solver,
					     PhysicalSource.SourceMapI sourceMap,
						 double[] omega,
						 double[] initialFunction,
						 double[] initialPartialT,
						 double[][] boundaryFunction,
						 double[][] boundaryPartialN,
						 double[] kappa) {

		super(solver, sourceMap, omega, initialFunction, initialPartialT, boundaryFunction, boundaryPartialN);

		this.kappa = kappa;

	}

	public double[] getKappa() { return this.kappa; }

	public void setKappa(double[] kappa) { this.kappa = kappa; }

}