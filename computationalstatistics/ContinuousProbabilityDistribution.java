package signalprocessing.computationalstatistics;

import signalprocessing.integralcalculus.IntegrationMappingI;

abstract public class ContinuousProbabilityDistribution extends ProbabilityDistribution implements IntegrationMappingI {

	protected int integrationHint;

	protected IntegrationManager iManager = new IntegrationManager();

	protected ContinuousProbabilityDistribution(int dim, int integrationHint) { 

		super(dim);

		this.integrationHint = integrationHint;

	}

	public int getIntegrationHint() { return this.integrationHint; }

	public void setIntegrationHint(int integrationHing) { this.integrationHint = integrationHing; }

}	