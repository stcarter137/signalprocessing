package signalprocessing.integralcalculus;

public class BetaFunction {

	public BetaFunction() {}

	public static double completeIntegration(double x, double y) {

		BetaIMapping imapping = new BetaFunction.BetaIMapping(x, y);

		RiemannIntegral integral = new RiemannIntegral(imapping, new IntegrationRegion.RectangularRegion());

		return integral.computeIntegral(new double[] {0}, new double[] {1.0}, IntegrationHints.ROMBERG_INTEGRATION_KEY);

	}

	public static class BetaIMapping implements IntegrationMappingI {

		protected double alpha;
		protected double beta;

		public BetaIMapping(double alpha, double beta) { 

			this.alpha = alpha; 
			this.beta = beta;

		}

		public double imap(double[] x_k) {

			return Math.pow(x_k[0], alpha - 1) * Math.pow(1 - x_k[0], beta - 1);

		}

	}

}