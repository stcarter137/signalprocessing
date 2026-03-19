package signalprocessing.matrixanalysis;

public class HessenbergFactorizationBuilder extends UnitaryFactorizationBuilder {

	public HessenbergFactorizationBuilder () { super(); }

	public void build(Object[] factors) {

		double[][] a_jk = (double[][])factors[0];
		double[][] u_jk = (double[][])factors[1];

		int m = u_jk.length;

		for(int j = 0; j < m - 2; j++) {

			double[][] w_jk = new double[(m - 1) - j][(m - 1) - j];
			double[][] z_jk = new double[m][m];

			for(int k = 0; k < w_jk.length; k++)
				w_jk[k][k] = 1.0;

			double[] d_k = new double[(m - 1) - j];

			for(int k = 0; k < d_k.length; k++)
				d_k[k] = a_jk[j + k  + 1][j];

			buildHouseholderReflection(w_jk, d_k, j);
			buildUnitaryTransformation(z_jk, w_jk);

			update(new Object[]{a_jk, u_jk, z_jk});

		}

	}

	protected void update(Object[] factors) {

		double[][] a_jk = (double[][])factors[0];
		double[][] u_jk = (double[][])factors[1];
		double[][] z_jk = (double[][])factors[2];

		double[][] p_jk = new double[z_jk.length][a_jk[0].length];
		Matrix.multiply(z_jk, a_jk, p_jk);

		double[][] r_jk = new double[p_jk.length][z_jk[0].length];
		Matrix.multiply(p_jk, z_jk, r_jk);

		double[][] w_jk = new double[z_jk.length][u_jk[0].length];
		Matrix.multiply(z_jk, u_jk, w_jk);

		for(int j = 0 ; j < a_jk.length; j++)
			System.arraycopy(r_jk[j], 0, a_jk[j], 0, a_jk[j].length);

		for(int j = 0 ; j < u_jk.length; j++)
			System.arraycopy(w_jk[j], 0, u_jk[j], 0, u_jk[j].length);

	}

}