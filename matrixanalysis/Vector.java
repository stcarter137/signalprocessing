package signalprocessing.matrixanalysis;

public class Vector {

	double[] coordinates;

	public Vector(int dimension) { this.coordinates = new double[dimension]; }

	public Vector(double[] coordinates) {

		this.coordinates = new double[coordinates.length];

		System.arraycopy(coordinates, 0, this.coordinates, 0, coordinates.length);

	}

	public static double[] crossproduct(double[] a_k, double[] b_k) {

		double[] c_k = new double[3];

		c_k[0] = a_k[1] * b_k[2] - a_k[2] * b_k[1];
		c_k[1] = a_k[2] * b_k[0] - a_k[0] * b_k[2];
		c_k[2] = a_k[0] * b_k[1] - a_k[1] * b_k[0];

		return c_k;

	}

	public static double norm(double[] b_k, int order) {

		double sum = 0.0;

		for(int k = 0; k < b_k.length; k++)
			sum += Math.pow(Math.abs(b_k[k]), order);

		return Math.pow(sum, 1.0 / order);

	}

	public static double[] getUnitWeights(int dim) {

		double[] u_k = new double[dim];

		for(int k = 0; k < u_k.length; k++)
			u_k[k] = 1.0;

		return u_k;

	}

	public static void fillVector(double[] b_k, double[] a_k, int[] indices_k) {

		int index = 0;

		for(int k = 0; k < indices_k.length; k++) 
			b_k[index++] = a_k[indices_k[k]];

	}

	public static double productElements(double[] b_k) {

		double product = 1.0;

		for(int k =0; k < b_k.length; k++)
			product *= b_k[k];

		return product;

	}

	public static double sumElements(double[] b_k) {

		double sum = 0;

		for(int k =0; k < b_k.length; k++)
			sum += b_k[k];

		return sum;

	}

	public static double[] subvector(double[] b_k, int startIndex, int endIndex) {

		double[] a_k = new double[endIndex - startIndex + 1];

		for(int k = 0; k < a_k.length; k++)
			a_k[k] = b_k[startIndex + k];

		return a_k;

	}

	public static int[] sequence(int m, int n) {

		int[] a_k = new int[n - m + 1];

		for(int k = 0; k < a_k.length; k++)
			a_k[k] = m + k;

		return a_k;

	}
	public static double innerProduct(double[] b_k, double[] c_k) {

		double sum = 0.0;

		for(int k = 0; k < b_k.length; k++)
			sum += b_k[k] * c_k[k];

		return sum;

	}

	public static double[] copy(double[] v1) {

		double[] v2 = new double[v1.length];

		System.arraycopy(v1, 0, v2, 0, v1.length);

		return v2;

	}

	public double innerProduct(Vector v2) {

		double product = coordinates[0] * v2.coordinate(0);

		for(int k = 1; k < coordinates.length; k++)
			product += coordinates[k] * v2.coordinates[k];

		return product;

	}

	public double norm(int order) {

		double sum = Math.pow(Math.abs(coordinates[0]), order);

		for(int k = 1; k < coordinates.length; k++)
			sum += Math.pow(Math.abs(coordinates[k]), order);

		return Math.pow(sum, 1.0 / order);

	}

	public void set(int k, double val) { this.coordinates[k] = val; }

	public double coordinate(int k) { return coordinates[k]; }

	public double[] copyCoordinates() {

		double[] copy = new double[coordinates.length];

		System.arraycopy(coordinates, 0, copy, 0, coordinates.length);

		return copy;

	}

	public double[] getCoordinates() { return this.coordinates; }

	public void setCoordinates(double[] coordinates) { this.coordinates = coordinates; }

}

