package signalprocessing.computationalstatistics;

import java.util.Random;

abstract public class DiscreteUnivariateDistribution extends DiscreteProbabilityDistribution {

	protected DiscreteUnivariateDistribution() {  super(UNIVARIATE_DIMENSIONS); }

	public RandomIntegerGenerator createRandomIntegerGenerator() { 

		Random generator = new Random();

		return new CumulativeMassRandomIntegerGenerator(this, generator); 

	}

	abstract public double mean();

	abstract public double variance();

	abstract public double probabilityMass(int k);

	public double cumulativeMass(int k) { return probability(0, k); }

	public double probability(int i, int j) { 

		double pr = 0.0;

		for(int k = i; k <= j; k++)
			pr += probabilityMass(k);

		return pr;

	}

	public double quantile(double p) {

		double pr = 0.0;

		int k = 0;

		while(pr < p) 
			pr += probabilityMass(k++);

		return k;

	}

}