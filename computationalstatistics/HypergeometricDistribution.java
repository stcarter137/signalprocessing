package signalprocessing.computationalstatistics;

import java.util.Random;

public class HypergeometricDistribution extends DiscreteUnivariateDistribution {

	public static final int SIZE_PARAMETER_INDEX = 0;
	public static final int SUCCESS_NUMBER_PARAMETER_INDEX = 1;
	public static final int DRAWS_NUMBER_PARAMETER_INDEX = 2;	

	public HypergeometricDistribution(int n, int r, int m) {  
	
		super(); 

		parameterBlock.setScalarParameter(SIZE_PARAMETER_INDEX, n);
		parameterBlock.setScalarParameter(SUCCESS_NUMBER_PARAMETER_INDEX, r);
		parameterBlock.setScalarParameter(DRAWS_NUMBER_PARAMETER_INDEX , m);


	}

	public void normalize() { this.normalizationFactor = 1.0; }

	public RandomIntegerGenerator createRandomIntegerGenerator() { 

		Random generator = new Random();

		double r = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_PARAMETER_INDEX);
		double m = parameterBlock.getScalarParameterValue(DRAWS_NUMBER_PARAMETER_INDEX);

		return new AliasingRandomIntegerGenerator(this, generator, (int)Math.min(r, m) + 1); 

	}	

	public double mean() { 

		double n = parameterBlock.getScalarParameterValue(SIZE_PARAMETER_INDEX);
		double r = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_PARAMETER_INDEX);
		double m = parameterBlock.getScalarParameterValue(DRAWS_NUMBER_PARAMETER_INDEX);

		return (m * r) / n;

	}

	public double variance() {

		double n = parameterBlock.getScalarParameterValue(SIZE_PARAMETER_INDEX);
		double r = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_PARAMETER_INDEX);
		double m = parameterBlock.getScalarParameterValue(DRAWS_NUMBER_PARAMETER_INDEX);

		return m * (r / n) * ((n - r) / n) * ((n - m) / (n - 1));

	}

	public double probabilityMass(int k) {

		int n = (int)parameterBlock.getScalarParameterValue(SIZE_PARAMETER_INDEX);
		int r = (int)parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_PARAMETER_INDEX);
		int m = (int)parameterBlock.getScalarParameterValue(DRAWS_NUMBER_PARAMETER_INDEX);

		return BinomialDistribution.binomialCoefficient(r, k) * BinomialDistribution.binomialCoefficient(n - r, m - k) / BinomialDistribution.binomialCoefficient(n, m);

	}

}