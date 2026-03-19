package signalprocessing.partialdifferentialequations;

public class HyperbolicPDE extends PartialDifferentialEquation {

	protected double[] rho;

	public HyperbolicPDE(HyperbolicPDESolver solver,
					     PhysicalSource.SourceMapI sourceMap,
						 double[] omega,
						 double[] initialFunction,
						 double[] initialPartialT,
						 double[][] boundaryFunction,
						 double[][] boundaryPartialN,
						 double[] rho) {

		super(solver, sourceMap, omega, initialFunction, initialPartialT, boundaryFunction, boundaryPartialN);

		this.rho = rho;

	}

	public double[] getRho() { return this.rho; }

	public void setRho(double[] rho) { this.rho = rho; }


}