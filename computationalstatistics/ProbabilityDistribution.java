package signalprocessing.computationalstatistics;

abstract public class ProbabilityDistribution {

	public static final int UNIVARIATE_DIMENSIONS = 1;	

	protected int dim;

	protected double normalizationFactor;

	protected ParameterBlock parameterBlock = new ParameterBlock();

	protected ProbabilityDistribution(int dim) { this.dim = dim; }	

	public int[] getConditionalIndices(int[] variableIndices_k) {

		int[] conditionalIndices = new int[dim];

		for(int k = 0; k < dim; k++)
			conditionalIndices[k] = k;

		for(int k = 0; k < variableIndices_k.length; k++)
			conditionalIndices = removeElement(conditionalIndices, variableIndices_k[k]);

		return conditionalIndices;

	}

	protected int[] removeElement(int[] indices, int j) {

		int[] newIndices = new int[indices.length - 1];

		int next = 0;

		for(int k = 0; k < indices.length; k++)
			if(indices[k] != j)
				newIndices[next++] = indices[k];

		return newIndices;

	}	

	abstract public void normalize();

	public int getDimension() { return this.dim; }

	public ParameterBlock getParameterBlock() { return this.parameterBlock; }

	public void setDimension(int dim) { this.dim = dim; }

	public void setParameterBlock(ParameterBlock parameterBlock) { this.parameterBlock = parameterBlock; }

} 