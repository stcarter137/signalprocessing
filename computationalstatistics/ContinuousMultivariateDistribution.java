package signalprocessing.computationalstatistics;

import signalprocessing.matrixanalysis.Matrix;
import signalprocessing.integralcalculus.RiemannIntegral;
import signalprocessing.integralcalculus.IntegrationMappingI;
import signalprocessing.integralcalculus.IntegrationRegion;

abstract public class ContinuousMultivariateDistribution extends ContinuousProbabilityDistribution implements CalculationConstantsI {

	protected ContinuousMultivariateDistribution(int dim, int integrationHint) {  super(dim, integrationHint); }

	public double probabilityDensity(double[] x_k) { return this.normalizationFactor * imap(x_k); }

	abstract public double[] meanK();

	abstract public double[][] covarianceJK();

	abstract protected void infinteIntegralApproximationLimits(double[][] r_jk);	

	abstract public double cumulativeDensity(double[] x_k);

	abstract public ContinuousMultivariateDistribution marginalMultivariateInstance(int[] marginalIndices_k);

	public void accept(ContextVisitorI visitor) { visitor.visit(this); }	

	public ContinuousMultivariateDistribution marginalBivariateInstance(int j, int k) {

		int[] n_k = new int[] {j, k};

		return marginalMultivariateInstance(n_k);

	}	

	abstract public ContinuousUnivariateDistribution marginalUnivariateInstance(int index);

	abstract public ContinuousMultivariateDistribution conditionalMultivariateInstance(int[] variableIndices_k, int[] conditionalIndices_k, double[] conditionalOutcomes_k);

	public ContinuousMultivariateDistribution conditionalBivariateInstance(int j, int k, int[] conditionalIndices_k, double[] conditionalOutcomes_k) {

		int[] n_k = new int[] {j, k};

		return conditionalMultivariateInstance(n_k, conditionalIndices_k, conditionalOutcomes_k);

	}

	public double probability(double[] a_k, double[] b_k) { 

		return this.normalizationFactor * iManager.integrate((IntegrationMappingI)this, new IntegrationRegion.RectangularRegion(), a_k, b_k, integrationHint);

	}

	public void centeredLinearTransformation(double[][] s_jk, double[] x_k, double[] z_k) {

		z_k = Matrix.multiply(s_jk, Matrix.subtract(x_k, this.meanK()));

	}

} 