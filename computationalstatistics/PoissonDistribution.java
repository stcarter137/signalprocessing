package signalprocessing.computationalstatistics;

public class PoissonDistribution extends DiscreteUnivariateDistribution {

	public static final int LAMBDA_PARAMETER_INDEX = 0;	

	public PoissonDistribution(double lambda) {  
	
		super(); 

		parameterBlock.setScalarParameter(LAMBDA_PARAMETER_INDEX, lambda);

		this.normalize();

	}

	public void normalize() { 

		double p0 = parameterBlock.getScalarParameterValue(LAMBDA_PARAMETER_INDEX);

		this.normalizationFactor = Math.exp(-p0); 

	}

	public double mean() { return parameterBlock.getScalarParameterValue(LAMBDA_PARAMETER_INDEX); }

	public double variance() { return parameterBlock.getScalarParameterValue(LAMBDA_PARAMETER_INDEX); }

	public double probabilityMass(int k) {

		double p0 = parameterBlock.getScalarParameterValue(LAMBDA_PARAMETER_INDEX);

		double ifactorial = 1.0;

		for(int j = k; j > 0; j--)
			ifactorial /= j;

		return normalizationFactor * Math.pow(p0, k) * ifactorial;

	}

}