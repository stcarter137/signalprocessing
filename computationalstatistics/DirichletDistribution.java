package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.IntegrationHints;
import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.IntegrationRegion;
import signalprocessing.matrixanalysis.Matrix;
import signalprocessing.matrixanalysis.Vector;

public class DirichletDistribution extends ContinuousMultivariateDistribution{

	public static final int ALPHA_VECTOR_INDEX = 0;
	public static final int WEIGHTS_VECTOR_INDEX = 1;

	public DirichletDistribution(double[] alpha_k) { 

		this(alpha_k, Vector.getUnitWeights(alpha_k.length - 1)); 

	}	

	public DirichletDistribution(double[] alpha_k, double[] weights_k) {

		super(alpha_k.length - 1, IntegrationHints.MONTE_CARLO_INTEGRATION_KEY);

		System.arraycopy(alpha_k, 0, parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, this.dim + 1);
		System.arraycopy(weights_k, 0, parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, this.dim);

		normalize();

	}

	public static double[] generateNextDirichletRandomVector(java.util.Random generator, double[] alpha_k) {

		double[] random_k = new double[alpha_k.length];

		for(int k = 0; k < alpha_k.length; k++)
			random_k[k] = GammaDistribution.generateNextExponentialRandom(generator, alpha_k[k]);

		double sum = Vector.sumElements(random_k);

		for(int k = 0; k < random_k.length; k++) 
			random_k[k] /= sum;		

		return random_k;

	}

	public double[] meanK() {

		double[] alpha_k = new double[dim + 1];
		double[] weights_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double alpha = Vector.sumElements(alpha_k);

		for(int k = 0; k < alpha_k.length; k++)
			alpha_k[k] /= (weights_k[k] * alpha);

		return alpha_k;
	
	}

	public double[][] covarianceJK() {

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double alpha = Vector.sumElements(alpha_k);

		double[][] cov_jk = new double[dim][dim];
		double[][] iden_jk = Matrix.identityBlock(dim);

		for(int j = 0; j < dim; j++) {
			for(int k = 0; k < dim; k++) {

				double alphaPrimeJ = alpha_k[j] / alpha;
				double alphaPrimeK = alpha_k[k] / alpha; 

				cov_jk[j][k] = (iden_jk[j][k] * alphaPrimeJ - alphaPrimeJ * alphaPrimeK) / (weights_k[j] * weights_k[k] * alpha + 1);
			
			}		
		
		}

		return cov_jk;

	}

	public double cumulativeDensity(double[] x_k) { 

		return this.normalizationFactor * iManager.integrate((IntegrationMappingI)this, new IntegrationRegion.SimplexRegion(), new double[x_k.length], x_k, IntegrationHints.MONTE_CARLO_INTEGRATION_KEY);

	}

	public double imap(double[] x_k) {

		double sum = java.util.Arrays.stream(x_k).sum();

		if(sum > 1.0)
			throw new DirichletSupportException();

		double sumElements = Vector.sumElements(x_k);		

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];
		
		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double polynomialTerm= 1.0;

		for(int k = 0; k < weights_k.length; k++)
			polynomialTerm -= (weights_k[k] * x_k[k]);

		polynomialTerm = Math.pow(polynomialTerm, alpha_k[dim] - 1);

		for(int k = 0; k < dim; k++)
			polynomialTerm *= Math.pow(weights_k[k] * x_k[k], alpha_k[k] - 1);

		return polynomialTerm;

	} 

	public ContinuousMultivariateDistribution marginalMultivariateInstance(int[] marginalIndices_k) {

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);		
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double[] alpha_j = new double[marginalIndices_k.length + 1];
		double[] weights_j = new double[marginalIndices_k.length];

		Vector.fillVector(alpha_j, alpha_k, marginalIndices_k);
		Vector.fillVector(weights_j, weights_k, marginalIndices_k);
		
		alpha_j[alpha_j.length - 1] = Vector.sumElements(alpha_k);

		for(int k = 0; k < marginalIndices_k.length; k++)
			alpha_j[alpha_j.length - 1] -= alpha_k[marginalIndices_k[k]];

		return new DirichletDistribution(alpha_j, weights_j);

	}

	public ContinuousUnivariateDistribution marginalUnivariateInstance(int index) {

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);	
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double alpha = Vector.sumElements(alpha_k);

		alpha -= alpha_k[index];

		return new BetaDistribution(weights_k[index], alpha_k[index], alpha);

	} 

	public ContinuousMultivariateDistribution conditionalMultivariateInstance(int[] variableIndices_k, int[] conditionalIndices_k, double[] conditionalOutcomes_k ) {

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);		
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double[] alpha_j = new double[variableIndices_k.length + 1];
		double[] weights_j = new double[variableIndices_k.length];

		for(int k = 0; k < alpha_j.length - 1; k++)
			alpha_j[k] = alpha_k[variableIndices_k[k]];

		alpha_j[alpha_j.length - 1] = alpha_k[alpha_k.length - 1];

		double omega = 1.0;

		for(int k = 0; k < conditionalIndices_k.length; k++)
			omega -= weights_k[conditionalIndices_k[k]] * conditionalOutcomes_k[k];

		for(int k = 0; k < weights_j.length; k++)
			weights_j[k] = weights_k[variableIndices_k[k]] / omega;

		return new DirichletDistribution(alpha_j, weights_j);

	}

	public DirichletDistribution aggregateDirichletInstance(int[] indices_j, int[] indices_k) {

		double[] alpha_k = new double[this.dim + 1];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);	

		double[] alpha_j = new double[alpha_k.length - indices_k.length];

		for(int k = 0; k < indices_k.length; k++)
			alpha_j[k] = alpha_k[indices_j[k]] + alpha_j[indices_k[k]];

		for(int k = indices_k.length; k < alpha_j.length; k++)
			alpha_j[k] = alpha_k[indices_j.length + k];

		return new DirichletDistribution(alpha_j);

	}

	public double normalizationFactor() {

		double[] a_k = new double[2 + 1];
		double[] b_k = new double[2 + 1];

		for(int k = 0; k < a_k.length; k++) {

			a_k[k] = 0.0;
			b_k[k] = 1.0;

		}

		return iManager.integrate((IntegrationMappingI)this, new IntegrationRegion.SimplexRegion(), a_k, b_k, IntegrationHints.MONTE_CARLO_INTEGRATION_KEY);

	} 

	public void normalize() { 

		double[] alpha_k = new double[this.dim + 1];
		double[] weights_k = new double[this.dim];

		System.arraycopy(parameterBlock.getVectorParameters(ALPHA_VECTOR_INDEX), 0, alpha_k, 0, alpha_k.length);	
		System.arraycopy(parameterBlock.getVectorParameters(WEIGHTS_VECTOR_INDEX), 0, weights_k, 0, weights_k.length);

		double alpha = Vector.sumElements(alpha_k);
		double gamma = Vector.productElements(weights_k);

		for(int k = 0; k < alpha_k.length; k++)
			gamma *= ContinuousUnivariateDistribution.gammaFunction(alpha_k[k]);

		this.normalizationFactor = gamma / ContinuousUnivariateDistribution.gammaFunction(alpha);

	}	

	protected void infinteIntegralApproximationLimits(double[][] r_jk) {}	


}