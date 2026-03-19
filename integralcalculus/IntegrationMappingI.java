package signalprocessing.integralcalculus;

public interface IntegrationMappingI {

	public double imap(double[] x_k);

	public static class IteratedIntegrationMapping implements IntegrationMappingI {

		protected double xj;

		protected IntegrationMappingI outerMapping;

		public IteratedIntegrationMapping(double xj, IntegrationMappingI outerMapping) { 

			this.xj = xj;

			this.outerMapping = outerMapping;

		}

		public double imap(double[] x_k) { 

			double[] y_k = new double[x_k.length + 1];

			for(int k = 0; k < y_k.length - 1; k++)
				y_k[k] = x_k[k];

			y_k[y_k.length - 1] = xj;

			return outerMapping.imap(y_k);

		}

	}

}