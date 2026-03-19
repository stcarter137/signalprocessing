package signalprocessing.computationalstatistics;

import signalprocessing.ordinarydifferentialequations.BesselFunction;
import signalprocessing.integralcalculus.IntegrationHints;
import signalprocessing.integralcalculus.IntegrationMappingI;

public class NoncentralChiSquaredDistribution extends ContinuousUnivariateDistribution {

	public static final int NONCENTRAL_DEGREES_OF_FREEDOM_INDEX = 0;
	public static final int NONCENTRAL_NONCENTRALITY_INDEX = 1;

	protected BesselFunction modifiedBesselFunction = new BesselFunction(BesselFunction.MODIFIED_BESSEL_FUNCTION_FIRST_KIND);

	public NoncentralChiSquaredDistribution() { super(); }

	public NoncentralChiSquaredDistribution(double nu, double lambda) {

		super();

		parameterBlock.setScalarParameter(NONCENTRAL_DEGREES_OF_FREEDOM_INDEX, nu);
		parameterBlock.setScalarParameter(NONCENTRAL_NONCENTRALITY_INDEX, lambda);

		normalize();

	}

	public double mean()  { 

		double p0 = parameterBlock.getScalarParameterValue(NONCENTRAL_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NONCENTRAL_NONCENTRALITY_INDEX);

		return p0 + p1; 

	}

	public double variance() { 

		double p0 = parameterBlock.getScalarParameterValue(NONCENTRAL_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NONCENTRAL_NONCENTRALITY_INDEX);

		return 2.0 * (p0 + (2 * p1)); 

	}

	public double imap(double[] x_k) {

		double p0 = parameterBlock.getScalarParameterValue(NONCENTRAL_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NONCENTRAL_NONCENTRALITY_INDEX);

		double exponentialTerm = Math.exp(-.5 * (x_k[0] + p1));
		double polynomialTerm = Math.pow(x_k[0] / p1, .25 * p0 - .5);

		double w = Math.max(Math.sqrt(p1 * x_k[0]), .01);

		int index = modifiedBesselFunction.getCurrentSolutionIndex(w);

		return exponentialTerm * polynomialTerm * modifiedBesselFunction.getCurrentSolutionElement(index); 

	}

	public double cumulativeDensity(double x) {

		double p0 = parameterBlock.getScalarParameterValue(NONCENTRAL_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NONCENTRAL_NONCENTRALITY_INDEX);

		double w  = Math.sqrt(p1 * x);

		modifiedBesselFunction.solveInterval(.01, w, p0 / 2 - 1);

		return .5 * iManager.integrate((IntegrationMappingI)this, 0, x, IntegrationHints.ROMBERG_INTEGRATION_KEY ); 

	}

	public void normalize() { this.normalizationFactor = 0.5; }

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {}	

}