package signalprocessing.computationalstatistics;

import signalprocessing.matrixanalysis.Matrix;

abstract public class DiscreteMultivariateDistribution extends DiscreteProbabilityDistribution {

	protected DiscreteMultivariateDistribution(int dim) { super(dim); }

	abstract public double[] meanK();

	abstract public double[][] covarianceJK();

	abstract public double probabilityMass(int[] k_i);

	abstract public DiscreteMultivariateDistribution marginalMultivariateInstance(int[] marginalIndices_k);

	abstract public DiscreteUnivariateDistribution marginalUnivariateInstance(int index);

	abstract public DiscreteMultivariateDistribution conditionalMultivariateInstance(int[] variableIndices_k, int[] conditionalIndices_k, int[] conditionalOutcomes_k);

	abstract public DiscreteUnivariateDistribution conditionalUnivariateInstance(int index, int[] conditionalIndices_k, int[] conditionalOutcomes_k);

	public double cumulativeMass(int[] k_i) { 

		int[] j_i = new int[k_i.length];

		return recursiveCumulativeProbability(j_i, k_i, k_i.length - 1); 

	}

	public double probability(int[] i_j, int[] k_j) { return recursiveCumulativeProbability(i_j, k_j, k_j.length - 1); }

	protected double recursiveCumulativeProbability(int[] j_i, int[] k_i, int index) {

		double sum = 0.0;

		for(int k = j_i[index]; k <= k_i[index]; k++) {

			int[] l_i = replaceCoordinate(j_i, index, k);

			if(index > 0) {

				int[] m_i = replaceCoordinate(k_i, index, k);

				sum += recursiveCumulativeProbability(l_i, m_i, index - 1);
			
			}

			else 
				sum += probabilityMass(l_i);

		}
		
		return sum;

	}

	protected int[] replaceCoordinate(int[] j_i, int i, int k) {

		int[] k_i = new int[j_i.length];

		for(int m = 0; m < j_i.length; m++)
			k_i[m] = j_i[m];

		k_i[i] = k; 

		return k_i;

	}

} 