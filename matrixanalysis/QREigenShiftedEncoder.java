package signalprocessing.matrixanalysis;

public class QREigenShiftedEncoder extends SimilarityEigenEncoder {

	public static final int RAYLEIGH_SHIFT_KEY = 0x00000A;

	protected int shiftKey = RAYLEIGH_SHIFT_KEY;

	public QREigenShiftedEncoder() {}

	public QREigenShiftedEncoder(int shiftKey) { this.shiftKey = shiftKey; }

	public void encode(Object[] components) {

		double[][] a_jk = (double[][])components[0];
		double[][] u_jk = (double[][])components[1];
		double[][] v_jk = (double[][])components[2];

		deflate(a_jk, u_jk, a_jk.length - 1);

	}

	protected void deflate(double[][] a_jk, double[][] u_jk, int index) {

		if(index > 0) {

			double[][] _a_jk = Matrix.diagonalBlock(a_jk, 0, index);
			double[][] _u_jk = Matrix.identityBlock(index + 1);

			new HessenbergFactorizationBuilder().build(new Object[]{_a_jk, _u_jk});

			Matrix.transpose(_u_jk);

			updateXjk(u_jk, _u_jk, SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY);

			while(!zeroThreshold(_a_jk, index)) {

				double shift = calculateShift(_a_jk, index);

				for(int j = 0; j <= index; j++)
					_a_jk[j][j] -= shift;

				double[][] _q_jk = Matrix.identityBlock(index + 1);

				new QRFactorizationBuilder().build(new Object[]{_a_jk, _q_jk});

				updateXjk(_a_jk, _q_jk, SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY);
				updateXjk(u_jk, _q_jk, SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY);

				for(int j = 0; j <= index; j++)
					_a_jk[j][j] += shift;

			}

			updateXjk(a_jk, _a_jk, SimilarityEigenEncoder.RQ_SUBSTITUTION_KEY);

			deflate(a_jk, u_jk, index - 1);

		}

	}

	protected boolean zeroThreshold(double[][] a_jk, int j) {

		double max = Math.abs(a_jk[j][0]);

		for(int k = 1; k < j; k++)
			if(Math.abs(a_jk[j][k]) > max)
				max = Math.abs(a_jk[j][k]);

		return max < SimilarityEigenEncoder.ZERO_THRESHOLD;

	}

	protected double calculateShift(double[][] a_jk, int index) {

		if(shiftKey == QREigenShiftedEncoder.RAYLEIGH_SHIFT_KEY)
			return a_jk[index][index];

		else
			return 0.0;

	}

	public int getShiftKey() { return this.shiftKey; }

	public void setShiftKey(int shiftKe) { this.shiftKey = shiftKey; }

}