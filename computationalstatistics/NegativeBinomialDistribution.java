package signalprocessing.computationalstatistics;

public class NegativeBinomialDistribution extends DiscreteUnivariateDistribution {

	public static final int SUCCESS_NUMBER_INDEX = 0;
	public static final int SUCCESS_PROBABILITY_INDEX = 1;	

	public NegativeBinomialDistribution(int r, double p) {  
	
		super(); 

		parameterBlock.setScalarParameter(SUCCESS_NUMBER_INDEX, r);
		parameterBlock.setScalarParameter(SUCCESS_PROBABILITY_INDEX, p);

	}

	public void normalize() { this.normalizationFactor = 1.0; }

	public double mean() { 

		double p0 = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_INDEX);

		return p0 * (1 - p1) / p1;

	}

	public double variance() {

		double p0 = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_INDEX);

		return p0 * (1 - p1) / Math.pow(p1, 2);

	}

	public double probabilityMass(int k) {

		double p0 = parameterBlock.getScalarParameterValue(SUCCESS_NUMBER_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(SUCCESS_PROBABILITY_INDEX);

		return BinomialDistribution.binomialCoefficient(k + (int)p0 - 1, k) * Math.pow(p1, p0) * Math.pow(1 - p1, k);

	}

	public int[] getSupport() { throw new RuntimeException(); }

}