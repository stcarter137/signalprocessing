package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.IntegrationHints;
import signalprocessing.integralcalculus.IntegrationMappingI;

public class UnivariateNormalDistribution extends ContinuousUnivariateDistribution {

	public static final int NORMAL_MU_INDEX = 0;
	public static final int NORMAL_SIGMA_SQUARED_INDEX = 1;

	public UnivariateNormalDistribution() { super(); }

	public UnivariateNormalDistribution(double mu, double sigmaSquared) {

		super();

		parameterBlock.setScalarParameter(NORMAL_MU_INDEX, mu);
		parameterBlock.setScalarParameter(NORMAL_SIGMA_SQUARED_INDEX, sigmaSquared);

		normalize();

	}

	public static double generateNextNormalRandom(java.util.Random generator, double m, double s) {

		ContinuousUnivariateDistribution normal = new UnivariateNormalDistribution(m, s);

		return normal.quantile(generator.nextDouble());

	}

	public static void generateNextNormalRandomPair(java.util.Random generator, double m, double s, double[] z_k, int k) {

		double u = 1;
		double v = 1;

		double w = 2;

		while(w > 1) {

			u = 2 * generator.nextDouble() - 1;
			v = 2 * generator.nextDouble() - 1;

			w = Math.pow(u, 2) + Math.pow(v, 2);

		}

		double z = Math.sqrt(-2 * Math.log(w) / 2);

		z_k[k + 0] = s * (u * z) + m;
		z_k[k + 1] = s * (v * z) + m;

	}

	public UnivariateNormalDistribution getInstance(MultivariateNormalDistribution pdf, int index) {

		double[] m_k = pdf.meanK();

		double[][] s_jk = pdf.covarianceJK();

		return new UnivariateNormalDistribution(m_k[index], s_jk[index][index]);

	}	

	public double mean()  { return parameterBlock.getScalarParameterValue(NORMAL_MU_INDEX); }

	public double variance() { return parameterBlock.getScalarParameterValue(NORMAL_SIGMA_SQUARED_INDEX); }

	public double probability(double x) {

		double p0 = parameterBlock.getScalarParameterValue(NORMAL_MU_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NORMAL_SIGMA_SQUARED_INDEX);

		double z = (x - p0) / Math.sqrt(p1);

		return this.normalizationFactor * imap(new double[] {z} );

	}

	public double imap(double[] x_k) {

		double q = -Math.pow(x_k[0], 2);		

		return Math.exp(q / 2.0);

	}

	public double cumulativeDensity(double x) {

		double p0 = parameterBlock.getScalarParameterValue(NORMAL_MU_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(NORMAL_SIGMA_SQUARED_INDEX);

		double z = (x - p0) / Math.sqrt(p1);

		double cdf = .5;

		if(z > 0) 
			cdf = cdf + normalizationFactor * iManager.integrate((IntegrationMappingI)this, 0, z, IntegrationHints.ROMBERG_INTEGRATION_KEY ); 

		else if(z < 0)
			cdf = .5 + cdf - cumulativeDensity(-z);

		return cdf;

	}

	public void normalize() { 

		this.normalizationFactor = 1.0 / Math.sqrt(2 * Math.PI); 

	}

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {

		double mu = this.mean();

		double delta = IntegrationManager.INFINITE_GAUSSIAN_INTEGRAL_SHIFT_FACTOR * Math.sqrt(this.variance());

		r_jk[0][0] = mu - delta;	
		r_jk[0][1] = mu + delta;

	}

} 