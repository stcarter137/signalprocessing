package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.IntegrationHints;
import signalprocessing.integralcalculus.IntegrationMappingI;

public class TDistribution extends ContinuousUnivariateDistribution {

	public static final int R_DEGREES_OF_FREEDOM_INDEX = 0;

	public TDistribution() { super(); }

	public TDistribution(double r) {

		super();

		parameterBlock.setScalarParameter(R_DEGREES_OF_FREEDOM_INDEX, r);

		normalize();

	}	

	public double mean()  { return 0; }

	public double variance() { 

		double p0 = parameterBlock.getScalarParameterValue(R_DEGREES_OF_FREEDOM_INDEX);
		return p0 / (p0 - 2); 

	}

	public double imap(double[] x_k) {

		double r = parameterBlock.getScalarParameterValue(R_DEGREES_OF_FREEDOM_INDEX);
		
		double s = .5 * (r + 1);
		
		return 1.0 / Math.pow(1 + Math.pow(x_k[0], 2) / r, s);

	}

	public double cumulativeDensity(double x) { 

		double cdf = .5;

		if(x > 0)
			cdf = cdf + normalizationFactor * iManager.integrate((IntegrationMappingI)this, 0, x, IntegrationHints.ROMBERG_INTEGRATION_KEY ); 

		else if(x < 0)
			cdf = .5 + cdf - cumulativeDensity(-x);

		return cdf;		

	}

	public void normalize() { 

		double r = parameterBlock.getScalarParameterValue(R_DEGREES_OF_FREEDOM_INDEX);

		this.normalizationFactor = (1.0 / Math.sqrt(Math.PI * r)) * ContinuousUnivariateDistribution.gammaFunction(.5 * (r + 1)) / ContinuousUnivariateDistribution.gammaFunction(.5 * r);

	}

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {

		double mu = this.mean();

		double delta = IntegrationManager.INFINITE_GAUSSIAN_INTEGRAL_SHIFT_FACTOR * Math.sqrt(this.variance());

		r_jk[0][0] = mu - delta;	
		r_jk[0][1] = mu + delta;

	}

} 