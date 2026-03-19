package signalprocessing.linearsystems;

import signalprocessing.matrixanalysis.Vector;

public class TridiagonalEquation extends LinearEquation {

	protected double[] a_k;
	protected double[] d_k;
	protected double[] c_k;
	protected double[] b_k;

	protected int jmin;
	protected int jmax;

	protected TridiagonalSolver solver;

	public TridiagonalEquation(TridiagonalSolver solver, double[] a_k, double[] d_k, double[] c_k, double[] b_k, int jmin, int jmax) {

		super(solver);

		this.a_k = a_k;//new double[a_k.length];
		this.d_k = d_k;//new double[d_k.length];
		this.c_k = c_k;//new double[c_k.length];
		this.b_k = b_k;//new double[b_k.length[;

	//	System.arraycopy(tridiagonal.getVectorAk(), 0, a_k, 0, a_k.length);
	//	System.arraycopy(tridiagonal.getVectorDk(), 0, d_k, 0, d_k.length);
	//	System.arraycopy(tridiagonal.getVectorCk(), 0, c_k, 0, c_k.length);
	//	System.arraycopy(tridiagonal.getVectorBk(), 0, b_k, 0, b_k.length);

	//	System.arraycopy(tridiagonal.getVectorAk(), 0, a_k, 0, a_k.length);
	//	System.arraycopy(tridiagonal.getVectorDk(), 0, d_k, 0, d_k.length);
	//	System.arraycopy(tridiagonal.getVectorCk(), 0, c_k, 0, c_k.length);
	//	System.arraycopy(tridiagonal.getVectorBk(), 0, b_k, 0, b_k.length);


		this.jmin = jmin;
		this.jmax = jmax;

	}

	public void residual(double[] x_k, double[] r_k) {

		int n = r_k.length;

		r_k[0] = b_k[0] - (d_k[0]* x_k[0] + c_k[0] * x_k[1]);

		for(int k = 1; k < n - 1; k++)
			r_k[k] = b_k[k] - (a_k[k - 1] * x_k[k -1] + d_k[k]* x_k[k] + c_k[k] * x_k[k + 1]);

		r_k[n - 1] = b_k[n - 1] - (a_k[n - 2]* x_k[n - 2] + d_k[n - 1] * x_k[n - 1]);

	}

	public void setVectorAk(double[] a_k) { this.a_k= a_k; }

	public void setVectorDk(double[] d_k) { this.d_k= d_k; }

	public void setVectorCk(double[] c_k) { this.c_k= c_k; }

	public void setVectorBk(double[] b_k) { this.b_k= b_k; }

	public void setJMin(int jmin) { this.jmin = jmin; }

	public void setJMax(int jmax) { this.jmax = jmax; }

	public int getJMin() { return this.jmin; }

	public int getJMax() { return this.jmax; }

	public double[] getVectorAk() { return this.a_k; }

	public double[] getVectorDk() { return this.d_k; }

	public double[] getVectorCk() { return this.c_k; }

	public double[] getVectorBk() { return this.b_k; }

}
