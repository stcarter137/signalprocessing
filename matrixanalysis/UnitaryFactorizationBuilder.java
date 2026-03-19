package signalprocessing.matrixanalysis;

abstract public class UnitaryFactorizationBuilder extends MatrixFactorizationBuilder {

	protected UnitaryFactorizationBuilder () { super(); }

	protected void buildHouseholderReflection(double[][] u_jk, double[] b_k, int j) {

		double norm = Vector.norm(b_k, 2);
		double beta = -(b_k[0] / Math.abs(b_k[0])) * norm;

		b_k[0] -= beta;

		double alpha = Math.sqrt(2.0) / Vector.norm(b_k, 2);

		for(int k = 0; k < b_k.length; k++)
			b_k[k] *= alpha;

		for(int i = 0; i < u_jk.length; i++)
			for(int k = 0; k < u_jk[i].length; k++)
				u_jk[i][k] -= b_k[i] * b_k[k];

	}

	protected void buildUnitaryTransformation(double[][] u_jk, double[][] w_jk) {

		int n = u_jk.length - w_jk.length;

		for(int k = 0; k < n; k++)
			u_jk[k][k] = 1.0;

		for(int k = 0; k < w_jk.length; k++)
			for(int m = 0; m < w_jk[k].length; m++)
				u_jk[n + k][n + m] = w_jk[k][m];

	}

	abstract protected void update(Object[] factors);

}