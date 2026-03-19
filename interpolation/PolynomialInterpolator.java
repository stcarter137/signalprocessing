package signalprocessing.interpolation;

public class PolynomialInterpolator implements InterpolatorI  {

	public static final int LAGRANGE_POLYNOMIAL_INTERPOLATION = 0x0000BC;

	public static final int HERMITE_POLYNOMIAL_INTERPOLATION = 0x0000BD;

	public static final int CONSTANT_INTERPOLATION = 0x0000BE;

	public PolynomialInterpolator() {}

	public double interpolate(double t, double[] t_k, double[] z_k, int n, int m, int key) {

		if(key == LAGRANGE_POLYNOMIAL_INTERPOLATION)
			return PolynomialInterpolator.lagrangeInterpolation(t, t_k, z_k, n, m);

		else if(key == HERMITE_POLYNOMIAL_INTERPOLATION)
			return PolynomialInterpolator.hermiteInterpolation(t, t_k, z_k, n, m);

		throw new RuntimeException();

	}

	public static double lagrangeInterpolation(double t, double[] t_k, double[] z_k, int n, int m) {

		double[][] c_jk = new double[t_k.length][];

		for(int k = 0; k < t_k.length; k++)
			c_jk[k] = new double[t_k.length - k];

		for(int k = 0; k < t_k.length; k++)
			c_jk[k][0] = z_k[k];

		for(int k = 1; k < t_k.length; k++)
			for(int j = 0; j < t_k.length - k; j++)
				c_jk[j][k] = (c_jk[j + 1][k - 1] - c_jk[j][k - 1]) /(t_k[j + k] - t_k[j]);

		return newtonPolynomial(t, t_k, c_jk);

	}

	public static double hermiteInterpolation(double t, double[] t_k, double[] z_k, int n , int m) {

		double[][] c_jk = new double[t_k.length][];

		for(int k = 0; k < t_k.length; k++)
			c_jk[k] = new double[t_k.length - k];

		for(int k = 0; k < m; k++)
			for(int j = 0; j < n; j++)
				c_jk[n * k + j][0] = z_k[k * n];

		for(int k = 1; k < t_k.length; k++) {
			for(int j = 0; j < t_k.length - k; j++) {

				int p = j / n;
				int q = (j + k) / n;

				if(p == q)
					c_jk[j][k] = z_k[n * q + k] / factorial(k);
				else
					c_jk[j][k] = (c_jk[j + 1][k - 1] - c_jk[j][k - 1]) /(t_k[j + k] - t_k[j]);

			}

		}

		return newtonPolynomial(t, t_k, c_jk);

	}

	public static double newtonPolynomial(double t, double[] t_k, double[][] c_jk) {

		double interpolation = c_jk[0][0];

		for(int k = 1; k < t_k.length; k++) {

			float differenceProduct = 1.0f;

			for(int j = 0; j < k; j++)
				differenceProduct *= (t - t_k[j]);

			interpolation += c_jk[0][k] * differenceProduct;

		}

		return interpolation;

	}

	public static int factorial(int n) {

		if(n <= 1)
			return 1;
		else
			return n * factorial(n - 1);

	}


}