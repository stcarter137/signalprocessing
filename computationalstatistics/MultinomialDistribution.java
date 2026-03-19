package signalprocessing.computationalstatistics;

import java.util.Random;
import signalprocessing.matrixanalysis.Vector;

public class MultinomialDistribution extends DiscreteMultivariateDistribution {

	public static final int TRIAL_NUMBER_PARAMETER_INDEX = 0;
	
	public static final int PROBABILITY_VECTOR_PARAMETER_INDEX = 0;		

	public MultinomialDistribution(int n, double[] p_k) { 

		super(p_k.length);

		parameterBlock.setScalarParameter(TRIAL_NUMBER_PARAMETER_INDEX, n);		

		System.arraycopy(p_k, 0, parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, this.dim);

		normalize();

	}	

	public void normalize() { this.normalizationFactor = 1.0; }

	public int[] generateNextRandomVector(Random generator) {

		int[] r_k = new int[dim];

		MultinomialDistribution multinomial = this;

		for(int k = 0; k < r_k.length; k++) {

			int n = (int)multinomial.getParameterBlock().getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);

			BinomialDistribution binomial = (BinomialDistribution)multinomial.marginalUnivariateInstance(0);
			AliasingRandomIntegerGenerator aliasor = new AliasingRandomIntegerGenerator(binomial, generator,  n + 1);
			
			r_k[k] = aliasor.nextRandomInteger();

			int[] j_k = Vector.sequence(1, dim - 1 - k);
			multinomial = (MultinomialDistribution)multinomial.conditionalMultivariateInstance(j_k, new int[] {0}, new int[] {r_k[k]} );

		}

		return r_k;

	}

	public double[] meanK() {

		double p0 = parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double[] m_k = new double[dim];

		for(int k = 0; k < m_k.length; k++)
			m_k[k] = p0 * p_k[k];

		return m_k;

	}

	public double[][] covarianceJK() {

		double p0 = parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double[][] s_jk = new double[dim][dim];

		for(int j = 0; j < dim; j++)
			for(int k = 0; k < dim; k++)
				s_jk[j][k]= p0 * p_k[j] * p_k[k];

		for(int k = 0; k < dim; k++)
			s_jk[k][k] = p0 * p_k[k] - s_jk[k][k];

		return s_jk;


	}

	public double probabilityMass(int[] k_i) {

		int n = (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX);

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double pr = 1.0;

		for(int i = 0; i < p_k.length; i++) {

			pr *= (BinomialDistribution.binomialCoefficient(n, k_i[i]) * Math.pow(p_k[i], k_i[i]));

			n -= k_i[i];

		}

		return pr;

	}

	public DiscreteMultivariateDistribution marginalMultivariateInstance(int[] marginalIndices_k) {

		int n = (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX); 

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double[] q_k = new double[marginalIndices_k.length + 1];

		for(int k = 0;  k < marginalIndices_k.length; k++)
			q_k[k] = p_k[marginalIndices_k[k]];

		q_k[q_k.length - 1] = 1.0;

		for(int k = 0;  k < marginalIndices_k.length; k++)
			q_k[q_k.length - 1] -= q_k[k];

		return new MultinomialDistribution(n, q_k);

	}

	public DiscreteUnivariateDistribution marginalUnivariateInstance(int index) {

		int n = (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX); 		

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		return new BinomialDistribution(n, p_k[index]);

	}

	public DiscreteMultivariateDistribution conditionalMultivariateInstance(int[] variableIndices_k, int[] conditionalIndices_k, int[] conditionalOutcomes_k) {

		int n = (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX); 

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double q = 1.0;

		for(int k = 0; k < conditionalIndices_k.length; k++)
			q -= p_k[conditionalIndices_k[k]];

		double[] q_k = new double[variableIndices_k.length];

		for(int k = 0; k < variableIndices_k.length; k++)
			q_k[k] = p_k[variableIndices_k[k]] / q;

		for(int k = 0; k < conditionalIndices_k.length; k++)
			n -= conditionalOutcomes_k[conditionalIndices_k[k]];

		return new MultinomialDistribution(n, q_k);

	}

	public DiscreteUnivariateDistribution conditionalUnivariateInstance(int index, int[] conditionalIndices_k, int[] conditionalOutcomes_k) {

		int n = (int)parameterBlock.getScalarParameterValue(TRIAL_NUMBER_PARAMETER_INDEX); 

		double[] p_k = new double[dim];

		System.arraycopy(parameterBlock.getVectorParameters(PROBABILITY_VECTOR_PARAMETER_INDEX), 0, p_k, 0, p_k.length);

		double q = 1.0;

		for(int k = 0; k < conditionalIndices_k.length; k++) 	
			q -= p_k[conditionalIndices_k[k]];
		
		for(int k = 0; k < conditionalIndices_k.length; k++)
			n -= conditionalOutcomes_k[conditionalIndices_k[k]];

		return new BinomialDistribution(n, p_k[index] / q);

	}

} 