package signalprocessing.computationalstatistics;

import signalprocessing.ordinarydifferentialequations.NIntegrationMappingI;

import signalprocessing.integralcalculus.IntegrationHints;

abstract public class SymmetricUnivariateDistribution extends ContinuousUnivariateDistribution {

	protected SymmetricUnivariateDistribution() { super(); }
/*
	public double cumulativeDensity(double x) { 

		double cdf = 0.5;

		if(x > 0) {
			cdf = .5 + this.iManager.integrate((NIntegrationMappingI)this, 0, x, IntegrationHints.ODE_SOLVER_INTEGRATION_KEY);
		}

		else if(x < 0) {
			cdf = 1 - cumulativeDensity(-x);
		}

		return cdf;

	}			

	public double quantile(double p) {

		double x_q = 0.0;

		if(p > .5) {
			x_q = super.quantile(p);
		}

		else if(p < .5) {
			x_q = -super.quantile(1 - p);
		}

		return x_q;

	}
*/	
}