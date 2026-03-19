package signalprocessing.integralcalculus;

import signalprocessing.matrixanalysis.Vector;
import signalprocessing.computationalstatistics.DirichletDistribution;

abstract public class IntegrationRegion {

	protected IntegrationRegion() {}

	public abstract double regionVolume(double[] a_k, double[] b_k);

	public abstract double montecarloAverage(IntegrationMappingI imapping, double[] a_k, double[] b_k);

	public static class RectangularRegion extends IntegrationRegion {

		public RectangularRegion() { super(); }

		public double regionVolume(double[] a_k, double[] b_k) {

			double volume = 1.0;

			for(int k = 0; k < a_k.length; k++)
				volume *= (b_k[k] - a_k[k]);

			return volume;

		}

		public double montecarloAverage(IntegrationMappingI imapping, double[] a_k, double[] b_k) {

			double isum = 0.0;

			java.util.Random generator = new java.util.Random();

			for(int j = 0; j < IntegrationHints.MONTE_CARLO_SAMPLE_N; j++) {

				double[] sample_k = new double[a_k.length];

				for(int k = 0; k < sample_k.length; k++) 
					sample_k[k] = (b_k[k] - a_k[k]) * generator.nextDouble() + a_k[k];

				isum += imapping.imap(sample_k);

			}

			return  isum / IntegrationHints.MONTE_CARLO_SAMPLE_N;

		}

	}

	public static class SimplexRegion extends IntegrationRegion {

		public SimplexRegion() { super(); }

		public double regionVolume(double[] a_k, double[] b_k) {

			double volume = 1.0;

			for(int k = 0; k < a_k.length; k++)
				volume *= ((b_k[k] - a_k[k]) / (k + 1));

			return volume;

		}

		public double montecarloAverage(IntegrationMappingI imapping, double[] a_k, double[] b_k) {

			double isum = 0.0;

			java.util.Random generator = new java.util.Random();

			for(int j = 0; j < IntegrationHints.MONTE_CARLO_SAMPLE_N; j++) {

				double[] sample_k = DirichletDistribution.generateNextDirichletRandomVector(generator, Vector.getUnitWeights(a_k.length + 1));

				isum += imapping.imap(Vector.subvector(sample_k, 0, sample_k.length - 2));

			}

			return  isum / IntegrationHints.MONTE_CARLO_SAMPLE_N;		

		}


	}

} 