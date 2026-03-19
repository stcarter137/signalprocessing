package signalprocessing.integralcalculus;

public class RiemannIntegral {

	protected IntegrationMappingI imapping;

	protected IntegrationRegion iregion;

	public RiemannIntegral(IntegrationMappingI imapping, IntegrationRegion iregion) { 

		this.imapping = imapping; 
		this.iregion = iregion;

	}

	public double computeIntegral(double[] a_k, double[] b_k, int integrationKey) {

		if(integrationKey == IntegrationHints.MONTE_CARLO_INTEGRATION_KEY)
			return RiemannIntegral.computeMonteCarloIntegration(a_k, b_k, this.imapping, this.iregion);

		else if(integrationKey == IntegrationHints.ROMBERG_INTEGRATION_KEY)
			return RiemannIntegral.computeRombergIntegration(a_k, b_k, this.imapping, this.iregion);

		else if(integrationKey == IntegrationHints.HYBRID_INTEGRATION_KEY)
			return RiemannIntegral.computeHybridIntegration(a_k, b_k, this.imapping, this.iregion);

		throw new RuntimeException();

	}

	public static double computeMonteCarloIntegration(double[] a_k, double[] b_k, IntegrationMappingI imapping, IntegrationRegion iregion) {

		double tau = 0.0;

		for(int k = 0; k < 100; k++)
			tau += iregion.regionVolume(a_k, b_k) * iregion.montecarloAverage(imapping, a_k, b_k);

		return tau / 100;

	}

	public static double computeRombergIntegration(double[] a_k, double[] b_k, IntegrationMappingI imapping, IntegrationRegion iregion) {

		int N = 10;

		double h = b_k[0] - a_k[0];

		double[][] R_jk = new double[N + 1][N + 1];

		R_jk[0][0] = .5 * (b_k[0] - a_k[0]) * (imapping.imap(new double[] {a_k[0] + b_k[0]}));

		for(int j = 1; j < R_jk.length; j++) {

			h *= .5;

			int M = (int)Math.pow(2, j - 1) + 1;

			double fsum = 0.0;

			for(int m = 1; m < M; m++)
				fsum += imapping.imap( new double[] {a_k[0] + (2 * m - 1) * h} );

			R_jk[j][0] = .5 * R_jk[j - 1][0] + h * fsum;

			for(int k = 1; k < R_jk[0].length; k++)
				R_jk[j][k] = R_jk[j][k - 1] + (R_jk[j][k - 1] - R_jk[j - 1][k - 1]) / (Math.pow(4, k) - 1);

		}

		return R_jk[N - 1][N - 1];

	}

	public static double computeHybridIntegration(double[] a_k, double[] b_k, IntegrationMappingI imapping, IntegrationRegion iregion) {

		double isum = 0.0;

		java.util.Random generator = new java.util.Random();

		for(int j = 0; j < IntegrationHints.MONTE_CARLO_SAMPLE_N; j++) {

			double xj = (b_k[0] - a_k[0]) * generator.nextDouble() + a_k[0];

			double[] d_k = new double[b_k.length - 1];
			double[] c_k = new double[a_k.length - 1];

			for(int k = 0; k < d_k.length; k++)
				d_k[k] = b_k[k] - xj;

			IntegrationMappingI iteratedMapping = new IntegrationMappingI.IteratedIntegrationMapping(xj, imapping);

			if(d_k.length > 1)
				isum += RiemannIntegral.computeHybridIntegration(c_k, d_k, iteratedMapping, iregion);
			else 
				isum += RiemannIntegral.computeRombergIntegration(c_k, d_k, iteratedMapping, iregion);

		}

		return (b_k[0] - a_k[0]) * (isum / IntegrationHints.MONTE_CARLO_SAMPLE_N);

	}

}