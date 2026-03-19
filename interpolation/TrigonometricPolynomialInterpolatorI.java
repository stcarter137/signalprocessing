package signalprocessing.interpolation;

public interface TrigonometricPolynomialInterpolatorI {

	public void interpolate(double[] w_Re_k, double[] wIm_k, double[] zRe_k, double[] zIm_k, int[] m_k, double[] shift_k);

}