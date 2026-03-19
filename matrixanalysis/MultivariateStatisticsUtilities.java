package signalprocessing.matrixanalysis;

public class MultivariateStatisticsUtilities {

	public MultivariateStatisticsUtilities() { }

	public static double fetchSampleComponent_k(double[] randomVectorSample, int dimension, int k, int m) { return randomVectorSample[m * dimension + k]; }

	public static double k_mean(double[] randomVectorSample, int dimension, int k) {

		int n_samples = randomVectorSample.length / dimension;

		double sum_k = 0.0;

		for(int m = 0; m < n_samples; m++)
			sum_k += fetchSampleComponent_k(randomVectorSample, dimension, k, m);

		return sum_k / n_samples;

	}

	public static double covarianceMatrixComponent_jk(double[] randomVectorSample, int dimension, int j, int k) {

		int n_samples = randomVectorSample.length / dimension;

		double mean_j = k_mean(randomVectorSample, dimension, j);
		double mean_k = k_mean(randomVectorSample, dimension,  k);

		double product_jk = 0.0;

		for(int m = 0; m < n_samples; m++)
			product_jk += (fetchSampleComponent_k(randomVectorSample, dimension, j, m) - mean_j) * (fetchSampleComponent_k(randomVectorSample, dimension, k, m) - mean_k);

		return product_jk / n_samples;

	}

	public static double[] covarianceMatrix(double[] randomVectorSample, int dimension) {

		double[] matrix = new double[(int)Math.pow(dimension, 2)];

		for(int j = 0; j <  dimension; j++)
			for(int k = 0; k < dimension; k++)
				matrix[dimension * j + k] = covarianceMatrixComponent_jk(randomVectorSample, dimension, j, k);

		return matrix;

	}

}