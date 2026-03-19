package signalprocessing.computationalstatistics;

public class MultivariateMixtureModel {

	public static final int WEIGHTS_VECTOR_INDEX = 0;

	protected ContinuousMultivariateDistribution[] distributionArray;

	protected ParameterBlock parameterBlock = new ParameterBlock();

	protected int dimension;

	MultivariateMixtureModel(ContinuousMultivariateDistribution[] distributionArray, double[] weights_k) { 

		this.distributionArray = distributionArray; 

		System.arraycopy(weights_k, 0, parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, distributionArray.length - 1);

		this.dimension = distributionArray[0].dim;

	}

	public double probabilityDensity(double[] x_k) {

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		double pr = 0.0;

		for(int k = 0; k < w_k.length; k++)
			pr += w_k[k] * distributionArray[k].probabilityDensity(x_k);

		return pr;

	}

	public double cumulativeDensity(double[] x_k) {

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		double pr = 0.0;

		for(int k = 0; k < w_k.length; k++)
			pr += w_k[k] * distributionArray[k].cumulativeDensity(x_k);

		return pr;

	}

	public double probability(double[] a_k, double[] b_k) {

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		double pr = 0.0;

		for(int k = 0; k < w_k.length; k++)
			pr += w_k[k] * distributionArray[k].probability(a_k, b_k);

		return pr;

	}

	public double[] meanK() {

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);
			
		double[] m_k = new double[distributionArray[0].getDimension()];

		for(int k = 0; k < distributionArray.length ; k++) {

			 double[] t_j = distributionArray[k].meanK();

			 for(int j = 0; j < t_j.length; k++)
			 	m_k[j] += w_k[k] * t_j[j];

		}

		return m_k;

	}

	public double[][] covarianceJK() {

		double[][] s_jk = new double[distributionArray[0].dim][distributionArray[0].dim];

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		double[] m_k = this.meanK();

		for(int j = 0; j < distributionArray[0].dim; j++) {
			for(int k = 0; k < distributionArray[0].dim; k++) {

				for(int m = 0; m < distributionArray.length; m++) {

			 		double[] t_m = distributionArray[m].meanK();
					double[][] r_jk = distributionArray[m].covarianceJK();

					s_jk[j][k] += w_k[m] * (r_jk[j][k] + (t_m[j] - m_k[j]) * (t_m[k] - m_k[k]));

				}

			}

		}

		return s_jk;

	}

	public MultivariateMixtureModel marginalMultivariateMixtureInstance(int[] marginalIndices_k) {	

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		ContinuousMultivariateDistribution[] marginalDistributionArray = new ContinuousMultivariateDistribution[this.distributionArray.length];

		for(int k = 0; k < this.distributionArray.length; k++) 
			marginalDistributionArray[k] = this.distributionArray[k].marginalMultivariateInstance(marginalIndices_k);

		return new MultivariateMixtureModel(marginalDistributionArray, w_k);

	}

	public MultivariateMixtureModel marginalBivariateMixtureInstance(int j, int k) {	

		double[] w_k = new double[distributionArray.length];
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, w_k, 0, w_k.length - 1);

		ContinuousMultivariateDistribution[] marginalDistributionArray = new ContinuousMultivariateDistribution[this.distributionArray.length];

		for(int m = 0; m < this.distributionArray.length; m++) 
			marginalDistributionArray[m] = this.distributionArray[m].marginalBivariateInstance(j, k);

		return new MultivariateMixtureModel(marginalDistributionArray, w_k);

	}

}