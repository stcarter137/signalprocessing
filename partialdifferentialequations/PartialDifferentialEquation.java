package signalprocessing.partialdifferentialequations;

abstract public class PartialDifferentialEquation {

	protected double[] omega;
	protected double[] initialFunction;
	protected double[] initialPartialT;
	protected double[][] boundaryFunction;
	protected double[][] boundaryPartialN;

	protected PhysicalSource.SourceMapI sourceMap;
	protected PartialDifferentialEquationSolver solver;

	protected PartialDifferentialEquation(  PartialDifferentialEquationSolver solver,
											PhysicalSource.SourceMapI sourceMap,
											double[] omega,
											double[] initialFunction,
											double[] initialPartialT,
											double[][] boundaryFunction,
											double[][] boundaryPartialN) {

		this.solver = solver;
		this.sourceMap = sourceMap;

		this.initialFunction = initialFunction;
		this.initialPartialT = initialPartialT;
		this.boundaryFunction = boundaryFunction;
		this.boundaryPartialN = boundaryPartialN;

		this.omega = omega;

	}

	public void solution(double[] x_k, double t) { 

		solver.solve(this, x_k, t);  

	}

	public double[] polarGrid(double[] x_k) {

		double[] w_k = new double[256 * 256];

		for(int i = 0; i < w_k.length; i++) {

			double r = ((i % 256) / 256.0) * 32.0;
			double theta = ((i / 256 ) / 256.0 ) * 2.0 * Math.PI;

			double x = r * Math.sin(theta);
			double z = r * Math.cos(theta);

			int j = (int)(((x + 32) / 64) * 256);
			int k = (int)(((z + 32) / 64) * 256);

			w_k[i] = x_k[256 * k + j];

			System.out.println(w_k[i]);

		}

		return w_k;

	}

	public double[] getOmega() { return this.omega; }

	public double[] getInitialFunction() { return this.initialFunction; }

	public double[] getInitialPartialT() { return this.initialPartialT; }

	public double[][] getBoundaryFunction() { return this.boundaryFunction; }

	public double[][] getBoundaryPartialN() { return this.boundaryPartialN; }

	public PhysicalSource.SourceMapI getSourceMap() { return this.sourceMap; }

	public PartialDifferentialEquationSolver getSolver() { return this.solver; }

	public void setOmega(double[] omega) { this.omega = omega; }

	public void setInitialFunction(double[] initialFunction) { this.initialFunction = initialFunction; }

	public void setInitialPartialT(double[] initialPartialT) { this.initialPartialT = initialPartialT; }

	public void setBoundaryFunction(double[][] boundaryFunction) { this.boundaryFunction = boundaryFunction; }

	public void setBoundaryPartialN(double[][] boundaryPartialN) { this.boundaryPartialN = boundaryPartialN; }

	public void setSourceMap(PhysicalSource.SourceMapI sourceMap) { this.sourceMap = sourceMap; }

	public void setSolver(PartialDifferentialEquationSolver solver) { this.solver = solver; }

}