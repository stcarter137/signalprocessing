package signalprocessing.computationalstatistics;

public class FDistribution extends ContinuousUnivariateDistribution {

	public static final int R1_DEGREES_OF_FREEDOM_INDEX = 0;
	public static final int R2_DEGREES_OF_FREEDOM_INDEX = 1;	

	public FDistribution() { super(); }

	public FDistribution(double r1, double r2) {

		super();

		parameterBlock.setScalarParameter(R1_DEGREES_OF_FREEDOM_INDEX, r1);
		parameterBlock.setScalarParameter(R2_DEGREES_OF_FREEDOM_INDEX, r2);

		normalize();

	}

	public double mean()  { 

		double p1 = parameterBlock.getScalarParameterValue(1);
		return p1 / (p1 - 2); 

	}

	public double variance() { 

		double p0 = parameterBlock.getScalarParameterValue(R1_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(R2_DEGREES_OF_FREEDOM_INDEX);

		return 2 * Math.pow(p1 / (p1 - 2), 2) * (p0 + p1 - 2) / (p0 * (p1 - 2)); 

	}

	public double imap(double[] x_k) {

		double p0 = parameterBlock.getScalarParameterValue(R1_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(R2_DEGREES_OF_FREEDOM_INDEX);

		return Math.pow(x_k[0], p0 / 2 - 1) * Math.pow(1 + p0 * x_k[0] / p1, -(p0 + p1) / 2);

	}

	public void normalize() {

		double p0 = parameterBlock.getScalarParameterValue(R1_DEGREES_OF_FREEDOM_INDEX);
		double p1 = parameterBlock.getScalarParameterValue(R2_DEGREES_OF_FREEDOM_INDEX);

		this.normalizationFactor = Math.pow(p0 / p1, p0 / 2) * ContinuousUnivariateDistribution.gammaFunction((p0 + p1) / 2.0) / (ContinuousUnivariateDistribution.gammaFunction(p0 / 2.0) * ContinuousUnivariateDistribution.gammaFunction(p1 / 2.0)); 

	}

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {}	

} 