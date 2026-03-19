package signalprocessing.matrixanalysis;

abstract public class SimilarityEigenEncoder implements EigenEncoderI {

	public static final int UNITARY_MULTIPLICATION_KEY = 0x00000B;

	public static final int RQ_SUBSTITUTION_KEY = 0x00000C;

	public static final double ZERO_THRESHOLD = 1E-32;

	protected void updateXjk(double[][] x_jk, double[][] q_jk, int key) {

		if(key == SimilarityEigenEncoder.UNITARY_MULTIPLICATION_KEY) {

			double[][] p_jk = new double[x_jk.length][x_jk[0].length];

			for(int j = 0; j < q_jk.length; j ++)
				for(int k = 0; k < q_jk[0].length; k++)
					for(int m = 0; m < q_jk.length; m++)
						p_jk[j][k] += x_jk[j][m] * q_jk[m][k];

			for(int j = q_jk.length; j < p_jk.length; j++)
				for(int k = 0; k < q_jk[0].length; k++)
					for(int m = 0; m < q_jk.length; m++)
						p_jk[j][k] += x_jk[j][m] * q_jk[m][k];

			for(int j = 0; j < q_jk.length; j++)
				for(int k = q_jk[0].length; k < p_jk.length; k++)
					p_jk[j][k] = x_jk[j][k];

			for(int j = q_jk.length; j < p_jk.length; j++)
				for(int k = q_jk[0].length; k < p_jk[0].length; k++)
					p_jk[j][k] = x_jk[j][k];

			for(int k = 0; k < p_jk.length; k++)
				System.arraycopy(p_jk[k], 0, x_jk[k], 0, p_jk[k].length);

		}

		else if(key == SimilarityEigenEncoder.RQ_SUBSTITUTION_KEY) {

			for(int k = 0; k < q_jk.length; k++)
				System.arraycopy(q_jk[k], 0, x_jk[k], 0, q_jk[k].length);

		}

	}

}