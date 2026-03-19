package signalprocessing.computationalstatistics;

import signalprocessing.ordinarydifferentialequations.BetaFunction;
import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.IntegrationHints;

public class BetaDistribution extends ContinuousUnivariateDistribution {

	public static final int WEIGHT_PARAMETER_INDEX = 0;
	public static final int ALPHA_PARAMETER_INDEX = 1;
	public static final int BETA_PARAMETER_INDEX = 2;

	public BetaDistribution(double alpha, double beta) { this(1.0, alpha, beta); }

	public BetaDistribution(double weight, double alpha, double beta) {

		super();

		parameterBlock.setScalarParameter(WEIGHT_PARAMETER_INDEX, weight);
		parameterBlock.setScalarParameter(ALPHA_PARAMETER_INDEX, alpha);
		parameterBlock.setScalarParameter(BETA_PARAMETER_INDEX, beta);

		normalize();

	}

	public static double generateNextBetaRandom(java.util.Random generator, double alpha, double beta) {

		double randomX = GammaDistribution.generateNextExponentialRandom(generator, alpha);
		double randomY = GammaDistribution.generateNextExponentialRandom(generator, beta);

		return randomX / (randomX + randomY);

	}

	public double mean()  { 

		double weight = parameterBlock.getScalarParameterValue(WEIGHT_PARAMETER_INDEX);
		double p0 = parameterBlock.getScalarParameterValue(ALPHA_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(BETA_PARAMETER_INDEX);

		return p0 / (weight * (p0 + p1)); 

	}

	public double variance() { 

		double weight = parameterBlock.getScalarParameterValue(WEIGHT_PARAMETER_INDEX);
		double p0 = parameterBlock.getScalarParameterValue(ALPHA_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(BETA_PARAMETER_INDEX);

		return p0 * p1 / (Math.pow(weight, 2) * (p0 + p1 + 1) * Math.pow(p0 + p1, 2)); 

	}

	public double imap(double[] x_k) { 

		double weight = parameterBlock.getScalarParameterValue(WEIGHT_PARAMETER_INDEX);
		double p0 = parameterBlock.getScalarParameterValue(ALPHA_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(BETA_PARAMETER_INDEX);

		return Math.pow(weight * x_k[0], p0 -1) * Math.pow(1 - weight * x_k[0], p1 - 1);

	 }

	public void normalize() { 

		double weight = parameterBlock.getScalarParameterValue(WEIGHT_PARAMETER_INDEX);

		double p0 = parameterBlock.getScalarParameterValue(ALPHA_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(BETA_PARAMETER_INDEX);

		this.normalizationFactor = weight / ContinuousUnivariateDistribution.betaFunction(p0, p1);

	}
 
	protected void infinteIntegralApproximationLimits(double[][] r_jk) {}	

}