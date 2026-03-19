package signalprocessing.computationalstatistics;

import java.util.Random;

public class CumulativeMassRandomIntegerGenerator extends RandomIntegerGenerator {

	protected DiscreteUnivariateDistribution distribution;

	public CumulativeMassRandomIntegerGenerator(DiscreteUnivariateDistribution distribution, Random uniformGenerator) { 

		super(uniformGenerator);

		this.distribution = distribution;

	}

	public int nextRandomInteger() {

		double xr = uniformGenerator.nextDouble();
		double pr = 0.0;

		int k = -1;

		while(pr < xr) 
			pr += distribution.probabilityMass(++k);
	
		return k;

	}

}