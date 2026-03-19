package signalprocessing.computationalstatistics;

import signalprocessing.matrixanalysis.Matrix;
import signalprocessing.matrixanalysis.Vector;
import signalprocessing.matrixanalysis.SVDInverseSolver;
import signalprocessing.matrixanalysis.SymmetricDecompositionSolver;
import signalprocessing.matrixanalysis.QREigenShiftedEncoder;
import signalprocessing.matrixanalysis.AbstractInverseSolver;
import signalprocessing.linearsystems.CholeskyFactorizationSolver;
import signalprocessing.linearsystems.GaussSeidelSolver;
import signalprocessing.matrixanalysis.LinearSystemInverseSolver;
import signalprocessing.integralcalculus.IntegrationHints;
import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.IntegrationRegion;

public class MultivariateNormalDistribution extends ContinuousMultivariateDistribution{

	public static final int MU_VECTOR_INDEX = 0;
	public static final int COVARIANCE_MATRIX_INDEX = 1;	

	public MultivariateNormalDistribution(double[] mu_k, double[][] sigma_jk) {

		super(mu_k.length, IntegrationHints.MONTE_CARLO_INTEGRATION_KEY);

		System.arraycopy(mu_k, 0, parameterBlock.getVectorParameters(MU_VECTOR_INDEX), 0, this.dim);

		for(int k = 0; k < sigma_jk.length; k++)
			System.arraycopy(sigma_jk[k], 0, parameterBlock.getVectorParameters(COVARIANCE_MATRIX_INDEX + k), 0, dim);

		normalize();

	}

	public static MultivariateNormalDistribution createBivariateNormalInstance(double mu_x, double mu_y, double sigma_x, double sigma_y, double rho) {

		double covariance = rho * Math.sqrt(sigma_x * sigma_y);

		return new MultivariateNormalDistribution(new double[] {mu_x, mu_y}, new double[][] {{sigma_x, covariance}, {covariance, sigma_y}});

	}

	public static MultivariateNormalDistribution createTrivariateNormalInstance(double mu_x, double mu_y, double mu_z, double sigma_x, double sigma_y, double sigma_z, double rho_xy, double rho_xz, double rho_yz) {

		double covariance_xy = rho_xy * Math.sqrt(sigma_x * sigma_y);
		double covariance_xz = rho_xy * Math.sqrt(sigma_x * sigma_z);
		double covariance_yz = rho_xy * Math.sqrt(sigma_y * sigma_z);

		return new MultivariateNormalDistribution(new double[] {mu_x, mu_y, mu_z}, new double[][] {{sigma_x, covariance_xy, covariance_xz}, {covariance_xy, sigma_y, covariance_yz}, {covariance_xz, covariance_yz, sigma_z}});

	}

	public static double[] generateNextNormalRandomVector(java.util.Random generator, double[] m_k, double[][] s_jk) {

		double[][] t_jk = new double[s_jk.length][s_jk.length];

		CholeskyFactorizationSolver.factorize(s_jk, t_jk);

		int l = (int)Math.ceil(m_k.length / 2.0);

		double[] z_k = new double[2 * l];

		for(int k = 0; k < l; k++) 
			UnivariateNormalDistribution.generateNextNormalRandomPair(generator, 0.0, 1.0, z_k, 2 * k);

		double[] x_k = Matrix.multiply(t_jk, z_k);

		for(int k = 0; k < x_k.length; k++)
			x_k[k] = x_k[k] + m_k[k];

		return x_k;

	}

	public double[] meanK() {

		double[] mu_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(MU_VECTOR_INDEX), 0, mu_k, 0, mu_k.length);

		return mu_k;

	}

	public double[][] covarianceJK() {

		double[][] sigma_jk = new double[dim][dim]; 

		for(int k = 0; k < sigma_jk.length; k++)
			System.arraycopy(parameterBlock.getVectorParameters(COVARIANCE_MATRIX_INDEX + k), 0, sigma_jk[k], 0, sigma_jk.length);

		return sigma_jk;

	}

	public double cumulativeDensity(double[] x_k) { 

		return normalizationFactor * iManager.integrate((IntegrationMappingI)this, new IntegrationRegion.RectangularRegion(), new double[x_k.length], x_k, IntegrationHints.MONTE_CARLO_INTEGRATION_KEY); 

	}

	public double imap(double[] x_k) {

		double[][] s_jk = this.covarianceJK();
		double[][] t_jk = new double[dim][dim];

		Matrix.inverse(s_jk, t_jk, new LinearSystemInverseSolver(new CholeskyFactorizationSolver(dim)));

		double[] m_k = this.meanK();
		double[] z_k = new double[dim];

		for(int k = 0; k < z_k.length; k++)
			z_k[k] = x_k[k] - m_k[k];

		double q = Matrix.bilinearForm(z_k, t_jk, z_k);

		return Math.exp(-q / 2.0);

	}

	public void normalize() {

		double[][] s_jk = this.covarianceJK();

		double determinant = Matrix.determinant(s_jk);

		this.normalizationFactor = 1.0 / (Math.pow(CalculationConstantsI.ROOT_TAU_FACTOR, dim) * Math.sqrt(determinant));

	 }

	public MultivariateNormalDistribution linearTransformationDistribtution(double[][] a_jk, double[] b_k) {

		double[] m_k = this.meanK();
		double[][] s_jk = this.covarianceJK();		

		double[] u_k = Matrix.multiply(a_jk, m_k);
		double[] v_k = Matrix.add(u_k, b_k);

		double[][] p_jk = Matrix.multiply(s_jk, a_jk);
		Matrix.transpose(a_jk);

		double[][] q_jk = Matrix.multiply(a_jk, p_jk);
		Matrix.transpose(a_jk);

		return new MultivariateNormalDistribution(v_k, q_jk);

	}

	public ContinuousMultivariateDistribution marginalMultivariateInstance(int[] marginalIndices_k) {

		double[] m_k = this.meanK();
		double[][] s_jk = this.covarianceJK();

		MultivariatePartition partition = new MultivariatePartition(s_jk, m_k, marginalIndices_k);

		return new MultivariateNormalDistribution((double[])partition.getPartitionComponent(MultivariatePartition.M1_COMPONENT_KEY), (double[][])partition.getPartitionComponent(MultivariatePartition.S11_COMPONENT_KEY));

	}

	public ContinuousUnivariateDistribution marginalUnivariateInstance(int index) {

		double[] mean_k = this.meanK();

		double[][] covariance_jk = this.covarianceJK();

		return new UnivariateNormalDistribution(mean_k[index], covariance_jk[index][index]);

	}

	public ContinuousMultivariateDistribution conditionalMultivariateInstance(int[] variableIndices_k, int[] conditionalIndices_k, double[] conditionalOutcomes_k ) {

		double[] m_k = this.meanK();
		double[][] s_jk = this.covarianceJK();

		MultivariatePartition partition = new MultivariatePartition(s_jk, m_k, variableIndices_k, conditionalIndices_k);

		partition.setInverseComponent(MultivariatePartition.S22_COMPONENT_KEY, new SVDInverseSolver(new SymmetricDecompositionSolver(new QREigenShiftedEncoder())));

		double[] conditionalM_k = conditionalMeanK(partition, conditionalOutcomes_k);
		double[][] conditionalS_jk = conditionalCovarianceJK(partition, conditionalOutcomes_k);

		return new MultivariateNormalDistribution(conditionalM_k, conditionalS_jk);

	}

	protected double[][] conditionalCovarianceJK(MultivariatePartition partition, double[] y_k) {

		double[][] p_jk = Matrix.multiply((double[][])partition.getPartitionComponent(MultivariatePartition.INVERSE_S22_COMPONENT_KEY), (double[][])partition.getPartitionComponent(MultivariatePartition.S21_COMPONENT_KEY));
		double[][] q_jk = Matrix.multiply((double[][])partition.getPartitionComponent(MultivariatePartition.S12_COMPONENT_KEY), p_jk);

		return Matrix.subtract((double[][])partition.getPartitionComponent(MultivariatePartition.S11_COMPONENT_KEY), q_jk);

	}

	protected double[] conditionalMeanK(MultivariatePartition partition, double[] y_k) {

		double[] p_k = Matrix.multiply((double[][])partition.getPartitionComponent(MultivariatePartition.INVERSE_S22_COMPONENT_KEY), Matrix.add((double[])partition.getPartitionComponent(MultivariatePartition.M2_COMPONENT_KEY), y_k));
		double[] q_k = Matrix.multiply((double[][])partition.getPartitionComponent(MultivariatePartition.S12_COMPONENT_KEY), p_k);

		return Matrix.subtract((double[])partition.getPartitionComponent(MultivariatePartition.M1_COMPONENT_KEY), q_k);

	}

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {

		double[] m_k = this.meanK();

		PrincipalComponentAnalysis pca = new PrincipalComponentAnalysis();

		pca.principalComponents(covarianceJK());
		double[][] s_jk = pca.getPrincipalEigenvalueMatrix();		

		for(int k = 0; k < m_k.length; k++) {

			double delta = IntegrationManager.INFINITE_GAUSSIAN_INTEGRAL_SHIFT_FACTOR * Math.sqrt(s_jk[k][k]);

			r_jk[k][0] = m_k[k] - delta;	
			r_jk[k][1] = m_k[k] + delta;

		}

	}

} 