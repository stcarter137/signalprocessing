package signalprocessing.interpolation;

import signalprocessing.linearsystems.TridiagonalEquation;
import signalprocessing.linearsystems.ForwardTridiagonalSolver;

public class SplineInterpolator implements InterpolatorI  {

	public static final int CUBIC_SPLINE_INTERPOLATION = 0x0000FA;

	public SplineInterpolator() {}

	public double interpolate(double t, double[] t_k, double[] z_k, int n, int m, int key) {

		if(key == CUBIC_SPLINE_INTERPOLATION)
			return SplineInterpolator.naturalCubicSplineInterpolation(t, t_k, z_k, n, m);

		throw new RuntimeException();

	}

	public static double naturalCubicSplineInterpolation(double t, double[] t_k, double[] z_k, int n, int m) {

		int _n = t_k.length;

		double[] h_k = new double[_n - 1];
		double[] u_k = new double[_n - 1];
		double[] b_k = new double[_n - 1];
		double[] v_k = new double[_n - 1];
		double[] w_k = new double[_n ];

		for(int k = 0; k < h_k.length; k++) {

			h_k[k] = t_k[k + 1] - t_k[k];
			b_k[k] = 6.0f * (z_k[k + 1] - z_k[k]) / h_k[k];

		}

		for(int k = 1; k < u_k.length; k++) {

			u_k[k] = 2.0f * (h_k[k] + h_k[k - 1]);
			v_k[k] = b_k[k] - b_k[k - 1];

		}

		TridiagonalEquation equation = new TridiagonalEquation(new ForwardTridiagonalSolver(1, _n - 2), h_k, u_k, h_k, v_k, 1, _n - 2);
		equation.solution(w_k);

		return SplineInterpolator.naturalCubicSpline(t, t_k, h_k, z_k, w_k);

	}

	protected static double naturalCubicSpline(double t, double[] t_k, double[] h_k, double[] z_k, double[] w_k) {

		int index = knotIndexBegin(t, t_k);

		return w_k[index] * Math.pow(t_k[index + 1] - t, 3) / (6 * h_k[index]) +
		       w_k[index + 1] * Math.pow(t - t_k[index], 3) / (6 * h_k[index]) +
			   (z_k[index + 1] / h_k[index] - w_k[index + 1] * h_k[index] / 6) * (t - t_k[index]) +
			   (z_k[index] / h_k[index] - w_k[index] * h_k[index] / 6) * (t_k[index + 1] - t);

	}

	protected static int knotIndexBegin(double t, double[] t_k) {

		int index = -1;

		for(int k = 0; k < t_k.length - 1; k++)
			if(t >= t_k[k])
				index = k;
			else
				break;

		return index;

	}

}

