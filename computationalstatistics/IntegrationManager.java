package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.RiemannIntegral;
import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.IntegrationRegion;
import signalprocessing.integralcalculus.IntegrationHints;

public class IntegrationManager {

	public static final double INFINITE_GAUSSIAN_INTEGRAL_SHIFT_FACTOR = 6.0;

	public IntegrationManager() {}

	public double integrate(IntegrationMappingI imapping, IntegrationRegion iregion, double[] x0_k, double[] x1_k, int integrationKey) {

		RiemannIntegral integral = new RiemannIntegral(imapping, iregion);

		return integral.computeIntegral(x0_k, x1_k, integrationKey);

	}

	public double integrate(IntegrationMappingI imapping, double x0, double x1, int integrationKey) {

		return this.integrate(imapping, new IntegrationRegion.RectangularRegion(), new double[] {x0}, new double[] {x1}, integrationKey);

	}

}