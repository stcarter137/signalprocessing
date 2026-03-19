package signalprocessing.matrixanalysis;

public class QREigenUnshiftedEncoder extends SimilarityEigenEncoder {

	public QREigenUnshiftedEncoder() {}

	public void encode(Object[] components) {

		double[][] a_jk = (double[][])components[0];
		double[][] w_jk = (double[][])components[1];
		double[][] v_jk = (double[][])components[2];

		new HessenbergFactorizationBuilder().build(new Object[]{a_jk, w_jk});

		double[][] u_jk = new double[w_jk[0].length][w_jk.length];
		Matrix.transpose(w_jk, u_jk);

		while(!zeroThreshold(a_jk)) {

			double[][] q_jk = new double[u_jk.length][u_jk[0].length];

			for(int k = 0; k < q_jk.length; k++)
				q_jk[k][k] = 1.0;

			new QRFactorizationBuilder().build(new Object[]{a_jk, q_jk});

			updateXjk(a_jk, q_jk, SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY);
			updateXjk(u_jk, q_jk, SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY);

		}

		Matrix.transpose(u_jk, v_jk);

	}

	protected boolean zeroThreshold(double[][] a_jk) {

		double max = Math.abs(a_jk[1][0]);

		for(int j = 1; j < a_jk.length; j++)
			for(int k = 1; k < j; k++)
				if(Math.abs(a_jk[j][k]) > max)
					max = Math.abs(a_jk[j][k]);

		return max < SimilarityEigenEncoder.ZERO_THRESHOLD;

	}

}