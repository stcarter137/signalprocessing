package signalprocessing.interpolation;

import signalprocessing.matrixanalysis.Matrix;

public class DFTInterpolator implements TrigonometricPolynomialInterpolatorI {

	public static final int FORWARD_TRANSFORM = 0x00000A;
	
	public static final int INVERSE_TRANSFORM = 0x00000B;

	public static final int COMPLEX_CONJUGATE_FIRST_ARG = 0x00000C;

	public static final int COMPLEX_CONJUGATE_SECOND_ARG = 0x00000D;

	public static final int COMPLEX_CONJUGATE_BOTH_ARGS = 0x00000E;	

	public DFTInterpolator() {} 

	public void interpolate(double[] wRe_k, double[] wIm_k, double[] zRe_k, double[] zIm_k, int[] m_k, double[] shift_k) {

		Object[] dft = null;
		Object[] idft = null;		

		if(m_k.length > 1) {

	 		dft = this.dftNDShift(shift_k, zRe_k, zIm_k, m_k, DFTInterpolator.FORWARD_TRANSFORM);
			idft = this.dftNDSolve((double[])dft[0], (double[])dft[1], m_k, m_k.length, DFTInterpolator.INVERSE_TRANSFORM);

		}

		else {

			dft = this.dft1DShift(shift_k[0], zRe_k, zIm_k, m_k[0], DFTInterpolator.FORWARD_TRANSFORM);
			idft = this.dft1DSolve((double[])dft[0], (double[])dft[1], m_k[0], DFTInterpolator.INVERSE_TRANSFORM);

		}

		wRe_k = (double[])idft[0];
		wIm_k = (double[])idft[1];

	}

	public Object[] dft1DSolve(double[] cRe_k, double[] cIm_k, int m, int key) { 

		double[] fRe_k = new double[2 * cRe_k.length];
		double[] fIm_k = new double[2 * cIm_k.length];

		if(key == FORWARD_TRANSFORM)
			DFTInterpolator.dft1DSolve(0, cRe_k, cIm_k, fRe_k, fIm_k, m);

		else if(key == INVERSE_TRANSFORM)
			DFTInterpolator.idft1DSolve(0, cRe_k, cIm_k, fRe_k, fIm_k, m);

		return new Object[] {fRe_k, fIm_k};

	}

	public Object[] dftNDSolve(double[] cRe_k, double[] cIm_k, int[] m_k, int nDim, int key) { 

		double[] fRe_k = new double[2 * cRe_k.length];
		double[] fIm_k = new double[2 * cIm_k.length];

		if(key == FORWARD_TRANSFORM)
			DFTInterpolator.dftNDSolve(cRe_k, cIm_k, fRe_k, fIm_k, m_k, nDim);

		else if(key == INVERSE_TRANSFORM)
			DFTInterpolator.idftNDSolve(cRe_k, cIm_k, fRe_k, fIm_k, m_k, nDim);

		return new Object[] {fRe_k, fIm_k};

	}

	public Object[] dft1DShift(double shift, double[] cRe_k, double[] cIm_k, int m, int key) {

		Object[] dft = dft1DSolve(cRe_k, cIm_k, m, key);

		DFTInterpolator.dftShift((double[])dft[0], (double[])dft[1], new int[] {(int)Math.pow(2, m)}, new double[] {shift});

		return dft;

	}

	public Object[] dftNDShift(double[] shift_k, double[] cRe_k, double[] cIm_k, int[] m_k, int key) {

		int[] N_k = new int[m_k.length];

		for(int k = 0; k < N_k.length; k++)
			N_k[k] = (int)Math.pow(2, m_k[k]);

		Object[] dft = dftNDSolve(cRe_k, cIm_k, m_k, m_k.length, key);
	
		DFTInterpolator.dftShift((double[])dft[0], (double[])dft[1], N_k, shift_k);

		return dft;

	}


	public static void dft1DSolve(double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int m) {

		DFTInterpolator.dft1DSolve(0, cRe_k, cIm_k, fRe_k, fIm_k, m);

	}

	public static void dft1DSolve(int offset, double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int m) {

		int N = (int)Math.pow(2, m);

		double[] zRe_k = new double[N];
		double[] zIm_k = new double[N];

		storeUnityRoots(zRe_k, zIm_k, N);

		for(int k = 0; k < N; k++) {

			fRe_k[offset + k] = cRe_k[offset + k];
			fIm_k[offset + k] = cIm_k[offset + k];

		}

		for(int n = 0; n < m; n++) {

			int P = (int)Math.pow(2, m - n - 1);
			int Q = (int)Math.pow(2, n);

			for(int k = 0; k < P; k++) {
				for(int j = 0; j < Q; j++) {

					int index_nkj = Q * k + j;

					double uRe = fRe_k[offset + index_nkj];
					double uIm = fIm_k[offset + index_nkj];

					int index_mkj = Q * k  + (N / 2) + j;

					double vRe = zRe_k[j * P] * fRe_k[offset + index_mkj] - zIm_k[j * P] * fIm_k[offset + index_mkj];
					double vIm = zIm_k[j * P] * fRe_k[offset + index_mkj] + zRe_k[j * P] * fIm_k[offset + index_mkj];

					int index_nkj_ = 2 * Q * k + j;

					fRe_k[offset + cRe_k.length + index_nkj_] = (uRe + vRe) / 2;
					fIm_k[offset + cRe_k.length  + index_nkj_] = (uIm + vIm) / 2;

					fRe_k[offset + cRe_k.length  + index_nkj_ + Q] = (uRe - vRe) / 2;
					fIm_k[offset + cRe_k.length  + index_nkj_ + Q] = (uIm - vIm) / 2;

				}

			}

			for(int k = 0; k < N; k++) {

				fRe_k[offset + k] = fRe_k[offset + cRe_k.length + k];
				fIm_k[offset + k] = fIm_k[offset + cRe_k.length + k];

			}

		}

	}
/*
	public static void ffTransform2D(double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int m) {

		int N = (int)Math.pow(2, m);

		for(int j = 0; j < N; j++)
			ffTransform1D(N * j, cRe_k, cIm_k, fRe_k, fIm_k, m);

		for(int j = 0; j < N * N; j++) {

			cRe_k[j] = fRe_k[j];
			cIm_k[j] = fIm_k[j];
		}

		cRe_k = Matrix.transposeDimensions(cRe_k, 1, 0, N, 2);
		cIm_k = Matrix.transposeDimensions(cIm_k, 1, 0, N, 2);

		for(int j = 0; j < N; j++) {
			//System.out.println();
			ffTransform1D(N * j, cRe_k, cIm_k, fRe_k, fIm_k, m);

		}

	}
*/

/*
	public static void dftTransform2D(double[][] cRe_k, double[][] cIm_k, double[][] fRe_k, double[][] fIm_k, int m) {

		int N = (int)Math.pow(2, m);

		for(int j = 0; j < N; j++)
			dftTransform1D(N * j, cRe_k[j], cIm_k[j], fRe_k[j], fIm_k[j], m);

		cRe_k = Matrix.transposeDimensions(fRe_k, N, N);
		cIm_k = Matrix.transpose(fIm_k, N, N);

		fRe_k = new double[fRe_k.length][fRe_k[0].length];
		fIm_k = new double[fIm_k.length][fIm_k[0].length];

		for(int j = 0; j < N; j++)
			dftTransform1D(N * j, cRe_k[j], cIm_k[j], fRe_k[j], fIm_k[j], m);

		fRe_k = Matrix.transpose(fRe_k, N, N);
		fRe_k = Matrix.transpose(fIm_k, N, N);

	}
*/
	public static void dft1DSolve(double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int[] N_k, int[] m_k, int dim) {

		int L = cRe_k.length / N_k[dim - 1];

		cRe_k = Matrix.transposeDimensions(cRe_k, dim - 1, 0, N_k, m_k.length);
		cIm_k = Matrix.transposeDimensions(cIm_k, dim - 1, 0, N_k, m_k.length);		

		for(int k = 0; k < L; k++)
			dft1DSolve(N_k[dim - 1] * k, cRe_k, cIm_k, fRe_k, fIm_k, m_k[dim - 1]);	

		swap(N_k, 0, dim - 1);

	}

	public static void dftNDSolve(double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int[] m_k, int nDim) {

		int[] N_k = new int[m_k.length];

		for(int k = 0; k < N_k.length; k++) 
			N_k[k] = (int)Math.pow(2, m_k[k]);

		dft1DSolve(cRe_k, cIm_k, fRe_k, fIm_k, N_k, m_k, nDim);	

		for(int k = 0; k < cRe_k.length; k++) {

			cRe_k[k] = fRe_k[k];
			cIm_k[k] = fIm_k[k];

		}

		cRe_k = Matrix.transposeDimensions(cRe_k, 0, nDim - 1, N_k, m_k.length);
		cIm_k = Matrix.transposeDimensions(cIm_k, 0, nDim - 1, N_k, m_k.length);

		if(nDim > 1) 
			dftNDSolve(cRe_k, cIm_k, fRe_k, fIm_k, m_k, nDim - 1);
		
	}	

	public static void idft1DSolve(int offset, double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int m) {

		int N = (int)Math.pow(2, m);

		for(int k = 0; k < N; k++)
			cIm_k[offset + k] = -cIm_k[offset + k];

		DFTInterpolator.dft1DSolve(offset, cRe_k, cIm_k, fRe_k, fIm_k, m);

		for(int k = 0; k < N; k++) {

			fRe_k[offset + k] *=   N;
			fIm_k[offset + k] *=  -N;

		}

	}

	public static void idftNDSolve(double[] cRe_k, double[] cIm_k, double[] fRe_k, double[] fIm_k, int[] m_k, int nDim) {

		int N = (int)Math.pow(2, java.util.Arrays.stream(m_k).sum());

		for(int k = 0; k < cIm_k.length; k++)
			cIm_k[k] = -cIm_k[k];

		DFTInterpolator.dftNDSolve(cRe_k, cIm_k, fRe_k, fIm_k, m_k, nDim);

		for(int k = 0; k < cRe_k.length; k++) {

			fRe_k[k] *=   N;
			fIm_k[k] *=  -N;

		}

	}

	public static void dftShift(double[] cRe_k, double[] cIm_k, int[] N_k, double[] shift_k) {

		int N = Matrix.recursiveProduct(N_k, N_k.length - 1);

		for(int k = 0; k < N; k++) {

			int[] coords = new int[N_k.length];
			Matrix.recursiveIndicesFetch(coords, k, N_k.length, N_k);

			double omega = 0;

			for(int j = 0; j < coords.length; j++) 
				omega -= coords[j] * shift_k[j] / N_k[j];

			double zRe = Math.cos(2 * Math.PI * omega);
			double zIm = Math.sin(2 * Math.PI * omega);

			double re_k = zRe * cRe_k[k] - zIm * cIm_k[k];
			double im_k = zRe * cIm_k[k] + zIm * cRe_k[k];

			cRe_k[k] = re_k;
			cIm_k[k] = im_k;			

		}

	}

	public static void dftSpectrumProduct(double[] fRe_k, double[] fIm_k, double[] gRe_k, double[] gIm_k, int[] N_k) {

		int N = Matrix.recursiveProduct(N_k, N_k.length - 1);

		for(int k = 0; k < N; k++) {
	
			double zRe_k = fRe_k[k] * gRe_k[k] - fIm_k[k] * gIm_k[k];
			double zIm_k = fRe_k[k] * gIm_k[k] + fIm_k[k] * gRe_k[k];

			fRe_k[k] = N * zRe_k;
			fIm_k[k] = N * zIm_k;

		}

	}

	public static void dftSpectrumConjugateProduct(double[] fRe_k, double[] fIm_k, double[] gRe_k, double[] gIm_k, int[] N_k) {

		for(int k = 0; k < fIm_k.length; k++) 
			fIm_k[k] = -fIm_k[k];
		
		DFTInterpolator.dftSpectrumProduct(fRe_k, fIm_k, gRe_k, gIm_k, N_k);

	}

	protected static void storeUnityRoots(double[] zRe_k, double[] zIm_k, int N) {

		double w = 2 * Math.PI / N;

		for(int k = 0; k < N; k++) {

				zRe_k[k] = Math.cos(-k * w);
				zIm_k[k] = Math.sin(-k * w);
	
		}

	}

	protected static void swap(int[] N_k, int j, int k) {

		int p = N_k[j];

		N_k[j] = N_k[k];
		N_k[k] = p;

	}		

}