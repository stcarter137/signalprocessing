package signalprocessing.computationalstatistics;

import java.util.Random;

public class BinomialDistribution extends DiscreteUnivariateDistribution {

	public static final int TRIAL_NUMBER_PARAMETER_INDEX = 0;
	public static final int SUCCESS_PROBABILITY_PARAMETER_INDEX = 1;	

	public BinomialDistribution(int n, double p) {  
	
		super(); 

		parameterBlock.setScalarParameter(TRIAL_NUMBER_PARAMETER_INDEX, n);
		parameterBlock.setScalarParameter(SUCCESS_PROBABILITY_PARAMETER_INDEX, p);

	}

	public RandomIntegerGenerator createRandomIntegerGenerator() { 

		Random generator = new Random();

		return new AliasingRandomIntegerGenerator(this, generator, (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX) + 1); 

	}

	public static long binomialCoefficient(int n, int j) {

		long[] c_k = new long[] {1, 1}; 

		for(int k = 2; k < n + 1; k++) {

			long[] d_k = new long[k + 1];

			d_k[0] = 1;

			d_k[d_k.length - 1] = 1;

			for(int m = 1; m < d_k.length - 1; m++)
				d_k[m]= c_k[m] + c_k[m - 1];

			c_k = d_k;

		}

		return c_k[j];			

	}

	public void normalize() { this.normalizationFactor = 1.0; }

	public double mean() { 

		double p0 = parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_PARAMETER_INDEX);

		return p0 * p1;

	}

	public double variance() {

		double p0 = parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_PARAMETER_INDEX);

		return p0 * p1 * (1 - p1);

	}

	public double probabilityMass(int k) {

		double p0 = parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_PARAMETER_INDEX);

		return BinomialDistribution.binomialCoefficient((int)p0, k) * Math.pow(p1, k) * Math.pow(1 - p1, p0 - k);

	}

}