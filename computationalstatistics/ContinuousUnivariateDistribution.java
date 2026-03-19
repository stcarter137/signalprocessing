package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.GammaFunction;
import signalprocessing.integralcalculus.BetaFunction;
import signalprocessing.integralcalculus.IntegrationHints;

abstract public class ContinuousUnivariateDistribution extends ContinuousProbabilityDistribution {

	protected ContinuousUnivariateDistribution() {  super(UNIVARIATE_DIMENSIONS, IntegrationHints.ROMBERG_INTEGRATION_KEY); }

	abstract public double mean();

	abstract public double variance();

	public double probabilityDensity(double x) { return normalizationFactor * imap(new double[] {x}); }

	public double probability(double a, double b) { return cumulativeDensity(b) - cumulativeDensity(a); }

	public double cumulativeDensity(double x) { return this.normalizationFactor * iManager.integrate((IntegrationMappingI)this, 0, x, IntegrationHints.ROMBERG_INTEGRATION_KEY); }

	static public double betaFunction(double x, double y) { return BetaFunction.completeIntegration(x, y); }

	static public double gammaFunction(double s) {

		double f = Math.floor(s);

		double sigma = s - Math.floor(s);

		if(sigma == 0)
			return ContinuousUnivariateDistribution.gammaFunction((int)f, 0);

		else if(sigma == .5)
			return ContinuousUnivariateDistribution.gammaFunction((int)f, 1);

		else
			return GammaFunction.completeIntegration(s);

	}

	static protected double gammaFunction(int q, int r) {

		if(q == 1 && r == 0)
			return 1;

		else if(q == 0 && r == 1)
			return Math.sqrt(Math.PI);

		else
			return ((q - 1) + (.5 * r)) * gammaFunction(q - 1, r);

	}

	public double quantile(double x1, double x2, double p) {

		double y1 = cumulativeDensity(x1);
		double y2 = cumulativeDensity(x2); 

		double xc = (x1 + x2) / 2.0;
		double yc = cumulativeDensity(xc);

		double error = yc - p;

		if((x2 - x1) < .0000000000001 || Math.abs(error) < .00000000001) 
			return xc;

		else if(yc < p) 
			return quantile(xc, x2, p);
		
		else 
			return quantile(x1, xc, p);

	}

	public double quantile(double p) {

		double[] interval = new double[2];

		quantileApproximationInterval(p, interval);

		return quantile(interval[0], interval[1], p);


	}

	protected double getUpperQuantileBound(double p) {

		double x_sup = 4.0 * Math.sqrt(variance()) + mean();
		double cdf = cumulativeDensity(x_sup);

		if(cdf < p) {
		
			while(cdf < p) {
				x_sup *= 2;
				cdf = cumulativeDensity(x_sup);
			}
		
		}

		return x_sup;

	}

	protected double getLowerQuantileBound(double p) {

		double x_inf = 4.0 * Math.sqrt(variance()) + mean();
		double cdf = cumulativeDensity(x_inf);

		if(cdf > p) {
		
			while(cdf > p) {
				x_inf /= 2;
				cdf = cumulativeDensity(x_inf);
			}
		
		}

		return x_inf;

	}

	protected void quantileApproximationInterval(double p, double[] interval){

		interval[0] = getLowerQuantileBound(p);
		interval[1] = getUpperQuantileBound(p);

	}

} 