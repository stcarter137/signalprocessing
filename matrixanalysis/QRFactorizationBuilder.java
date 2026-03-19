package signalprocessing.matrixanalysis;

public class QRFactorizationBuilder extends UnitaryFactorizationBuilder {

	public QRFactorizationBuilder () { super(); }

	public void build(Object[] factors) {

		double[][] a_jk = (double[][])factors[0];
		double[][] u_jk = (double[][])factors[1];

		for(int j = 0; j < a_jk.length - 1; j++) {

			int m = a_jk.length;

			double[][] w_jk = new double[m - j][m - j];
			double[][] z_jk = new double[m][m];

			for(int k = 0; k < w_jk.length; k++)
				w_jk[k][k] = 1.0;

			double[] a_k = new double[a_jk.length - j];

			for(int k = 0; k < a_k.length; k++)
				a_k[k] = a_jk[j + k][j];

			buildHouseholderReflection(w_jk, a_k, j);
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

		double[][] w_jk = new double[z_jk.length][u_jk[0].length];
		Matrix.multiply(u_jk, z_jk, w_jk);

		for(int j = 0 ; j < a_jk.length; j++)
			System.arraycopy(p_jk[j], 0, a_jk[j], 0, a_jk[j].length);

		for(int j = 0 ; j < u_jk.length; j++)
			System.arraycopy(w_jk[j], 0, u_jk[j], 0, u_jk[j].length);

	}

}