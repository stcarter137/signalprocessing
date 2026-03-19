package signalprocessing.integralcalculus;

public class GammaFunction {

	public GammaFunction() {}

	public static double completeIntegration(double alpha) {

		GammaIMapping imapping = new GammaFunction.GammaIMapping(alpha);
		
		double t = imapping.getAsymptoticMaximum();

		RiemannIntegral integral = new RiemannIntegral(imapping, new IntegrationRegion.RectangularRegion());

		return integral.computeIntegral(new double[] {0}, new double[] {t}, IntegrationHints.ROMBERG_INTEGRATION_KEY);

	}

	public static class GammaIMapping implements IntegrationMappingI {

		protected double alpha;

		public GammaIMapping(double alpha) { this.alpha = alpha; }

		public double map(double t)  { return Math.pow(t, alpha - 1) * Math.exp(-t); }

		public double imap(double[] x_k) {

			return map(x_k[0]);

		}

		public double getAsymptoticMaximum() {

			double tstop = 1;

			while(map(tstop) > .00001)
				tstop = tstop + 1.0;

			return tstop;

		}

	}

}