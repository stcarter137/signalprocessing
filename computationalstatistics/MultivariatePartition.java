package signalprocessing.computationalstatistics;

import signalprocessing.matrixanalysis.AbstractInverseSolver;
import signalprocessing.matrixanalysis.Matrix;

public class MultivariatePartition {

	public static final int M1_COMPONENT_KEY = 0x00000F;
	public static final int M2_COMPONENT_KEY = 	0x00000E;

	public static final int S11_COMPONENT_KEY = 0x00000D;	
	public static final int S12_COMPONENT_KEY = 0x00000C;
	public static final int S21_COMPONENT_KEY = 0x00000B;		
	public static final int S22_COMPONENT_KEY = 0x00000A;
	
	public static final int INVERSE_S11_COMPONENT_KEY = 0x000000;
	public static final int INVERSE_S22_COMPONENT_KEY = 0x000001;

	protected double[] m1_k;
	protected double[] m2_k;

	protected double[][] s11_jk;
	protected double[][] s12_jk;
	protected double[][] s21_jk;
	protected double[][] s22_jk;

	protected double[][] t11_jk;
	protected double[][] t22_jk;

	public MultivariatePartition(double[][] s_jk, double[] m_k, int[] indices1_k) {

		int r = indices1_k.length;
		int l = r * r;

		this.m1_k = new double[r];		

		this.s11_jk = new double[r][r];	
		this.t11_jk = new double[r][r];

		for(int k = 0; k < r; k++)
			m1_k[k] = m_k[indices1_k[k]];

		for(int m = 0; m < l; m++)
			s11_jk[m / r][m % r] = s_jk[indices1_k[m / r]][indices1_k[m % r]];

	}

	public MultivariatePartition(double[][] s_jk, double[] m_k, int[] indices1_k, int[] indices2_k) {

		this(s_jk, m_k, indices1_k);

		int r = indices1_k.length;
		int s = indices2_k.length;		

		this.m2_k = new double[s];
			
		this.s12_jk = new double[r][s];
		this.s21_jk = new double[s][r];				

		this.s22_jk = new double[s][s];
		this.t22_jk = new double[r][r];		

		int l2 = r * s;
		int l3 = s * s;

		for(int k = 0; k < s; k++ )
			m2_k[k] = m_k[indices2_k[k]];

		for(int m = 0; m < l2; m++)
			s12_jk[m / r][m % r] = s_jk[indices1_k[m / r]][indices2_k[m % s]];

		for(int m = 0; m < l2; m++)
			s21_jk[m / r][m % r] = s_jk[indices2_k[m / s]][indices1_k[m % r]];	
				
		for(int m = 0; m < l3; m++)
			s22_jk[m / r][m % r] = s_jk[indices2_k[m / s]][indices2_k[m % s]];

	}

	public Object getPartitionComponent(int componentKey) {

		Object component = null;

		switch(componentKey) {

			case MultivariatePartition.M1_COMPONENT_KEY : component = m1_k;

			case MultivariatePartition.M2_COMPONENT_KEY : component = m2_k;

			case MultivariatePartition.S11_COMPONENT_KEY : component = s11_jk;

			case MultivariatePartition.S12_COMPONENT_KEY : component = s12_jk;

			case MultivariatePartition.S21_COMPONENT_KEY : component = s21_jk;							

			case MultivariatePartition.S22_COMPONENT_KEY : component = s22_jk;		

			case MultivariatePartition.INVERSE_S11_COMPONENT_KEY : component = t11_jk;	

			case MultivariatePartition.INVERSE_S22_COMPONENT_KEY : component = t22_jk;	

		}

		return component;

	}

	public void setInverseComponent(int componentKey, AbstractInverseSolver solver) {

		if(componentKey == S11_COMPONENT_KEY)
			Matrix.inverse(s11_jk, t11_jk, solver);

		else if(componentKey == S22_COMPONENT_KEY)
			Matrix.inverse(s22_jk, t22_jk, solver);

	}

}