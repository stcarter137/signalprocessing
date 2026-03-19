package signalprocessing.computationalstatistics;

import java.util.LinkedList;
import java.util.Collections;
import java.util.Random;

public class AliasingRandomIntegerGenerator extends RandomIntegerGenerator {

	protected double[] U_k;
	
	protected int[] T_k;

	public AliasingRandomIntegerGenerator(DiscreteUnivariateDistribution distribution, Random uniformGenerator, int supportSize) {

		super(uniformGenerator);
		
		T_k = new int[supportSize];		

		for(int k = 0; k < T_k.length; k++)
			T_k[k] = k;

		U_k = new double[supportSize];

		buildAliases(distribution);

	}

	public int nextRandomInteger() { 

		int n = U_k.length;

		double xf = n * uniformGenerator.nextDouble();

		double yi = Math.floor(xf);		
		double yf = xf - yi;

		int j = (int)yi;

		if(yf > U_k[j])
			j = T_k[j];

		return j;

	}

	protected LinkedList<ProbabilityTuple> generateWeights(DiscreteUnivariateDistribution distribution) {

		LinkedList<ProbabilityTuple> Q_k = new LinkedList<ProbabilityTuple>();

		int n = U_k.length;

		for(int k = 0; k < n; k++) {

			U_k[k] = n * distribution.probabilityMass(k);

			Q_k.add(new ProbabilityTuple(k));

		}

		return Q_k;

	}

	protected void buildAliases(DiscreteUnivariateDistribution distribution) {

		LinkedList<ProbabilityTuple> Q_k = this.generateWeights(distribution);

		Collections.sort(Q_k);

		ProbabilityTuple tail = Q_k.getLast();

		while(!Q_k.isEmpty() && U_k[tail.index] > 1.0) {

			ProbabilityTuple head = Q_k.getFirst();

			T_k[head.index] = tail.index;
			U_k[tail.index] = U_k[tail.index] + U_k[head.index] - 1;

			Q_k.remove();

			if(!Q_k.isEmpty()) {

				Collections.sort(Q_k);

				tail = Q_k.getLast(); 
				
			}

		}			

	}

	public double[] getWeightsArray() { return U_k; }

	public int[] getAliasesArray() { return T_k; }

	protected class ProbabilityTuple implements Comparable<ProbabilityTuple>  {

		protected int index;

		ProbabilityTuple(int index) { this.index = index; }

		public int compareTo(ProbabilityTuple pTuple) {

			if(U_k[this.index] > U_k[pTuple.index])
				return 1;

			else if(U_k[this.index] == U_k[pTuple.index])
				return 0;

			else 
				return -1;

		}

	}


}