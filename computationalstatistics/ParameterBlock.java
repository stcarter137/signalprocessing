package signalprocessing.computationalstatistics;

public class ParameterBlock {

	double[] parameters_k;
	
	double[][] parameters_jk;

	public ParameterBlock() { 

		this.parameters_k = new double[32]; 
		this.parameters_jk = new double[32][32];

	}

	public ParameterBlock(int n) { 

		this.parameters_k = new double[n]; 
		this.parameters_jk = new double[n][n];

	} 

	public double getScalarParameterValue(int k) { return parameters_k[k]; }

	public double getVectorParameterValue(int j, int k) { return parameters_jk[j][k]; }

	public double[] getScalarParameters() { return parameters_k; }

	public double[] getVectorParameters(int k) { return parameters_jk[k]; }

	public void setScalarParameter(int k, double val) { parameters_k[k] = val; }

	public void setVectorParameter(int j, int k, double val) { parameters_jk[j][k] = val; }

}