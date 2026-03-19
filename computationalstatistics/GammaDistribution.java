package signalprocessing.computationalstatistics;

import signalprocessing.ordinarydifferentialequations.GammaFunction;

public class GammaDistribution extends ContinuousUnivariateDistribution {

	public static final int GAMMA_ALPHA_INDEX = 0;
	public static final int GAMMA_BETA_INDEX = 1;

	public GammaDistribution() { super(); }

	public GammaDistribution(double alpha, double beta) {

		super();

		parameterBlock.setScalarParameter(GAMMA_ALPHA_INDEX, alpha);
		parameterBlock.setScalarParameter(GAMMA_BETA_INDEX, beta);

		normalize();

	}

	public double mean()  { 

		double p0 = parameterBlock.getScalarParameterValue(GAMMA_ALPHA_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(GAMMA_BETA_INDEX);

		return p0 * p1; 

	}

	public double variance() { 

		double p0 = parameterBlock.getScalarParameterValue(GAMMA_ALPHA_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(GAMMA_BETA_INDEX);

		return p0 * Math.pow(p1, 2); 

	}

	public double imap(double[] x_k) {

		double p0 = parameterBlock.getScalarParameterValue(GAMMA_ALPHA_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(GAMMA_BETA_INDEX);

		return Math.pow(x_k[0], p0 - 1) * Math.exp(-x_k[0] / p1);

	}

	public void normalize() { 

		double p0 = parameterBlock.getScalarParameterValue(GAMMA_ALPHA_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(GAMMA_BETA_INDEX);

		this.normalizationFactor = Math.pow(p1, -p0) / ContinuousUnivariateDistribution.gammaFunction(p0); 
	
	}

	public static double generateNextChiSquaredRandom(java.util.Random generator, double r) {

		return GammaDistribution.generateNextGammaRandom(generator, r + .5, 2);

	}

	public static double generateNextGammaRandom(java.util.Random generator, double alpha, double beta) {

		double iAlpha = Math.floor(alpha);
		double fAlpha = alpha - iAlpha;

		double sAlpha = 0.0;

		for(int k = 0; k < (int)iAlpha; k++)
			sAlpha += GammaDistribution.generateNextExponentialRandom(generator, beta);

		if(fAlpha > 0.0)
			sAlpha += GammaDistribution.generateNextPartialGammaRandom(generator, fAlpha, beta);

		return sAlpha;

	}

	public static double generateNextPartialGammaRandom(java.util.Random generator, double alpha, double beta) {

		ContinuousUnivariateDistribution gamma = new GammaDistribution(alpha, beta);

		return gamma.quantile(generator.nextDouble());

	}

	public static double generateNextExponentialRandom(java.util.Random generator, double beta) {

		double randomDouble = generator.nextDouble();

		return -beta * Math.log(1 - randomDouble);

	}

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {}	

	public static class ChiSquaredDistribution extends GammaDistribution {

		public ChiSquaredDistribution() { this(1.0); }

		public ChiSquaredDistribution(double r) { super(.5 * r, 2.0); }

	}

} 