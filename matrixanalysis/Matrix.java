package signalprocessing.matrixanalysis;

import signalprocessing.linearsystems.GaussSeidelSolver;
import signalprocessing.linearsystems.MatrixEquation;
import signalprocessing.combinatorics.PermutationGenerator;

public class Matrix {

	protected double[][] a_jk;

	public Matrix(int rows, int columns) { this.a_jk = new double[rows][columns]; }

	public Matrix(double[][] a_jk) { this.a_jk = a_jk; }

	public static void inverse(double[][] a_jk, double[][] b_jk, AbstractInverseSolver inverseSolver) {

		inverseSolver.solve(a_jk, b_jk);		

	}

	public static final double determinant(double[][] a_jk) {

		int[] pIndices_k = new int[a_jk.length];
		int[] d_k = new int[a_jk.length];

		for(int k = 0; k < pIndices_k.length; k++)
			pIndices_k[k] = k; 

		for(int k = 0; k < d_k.length; k++)
			d_k[k] =  -1;	 

		PermutationGenerator generator = new PermutationGenerator();

		double sum = permutationProduct(a_jk, pIndices_k);

		while(generator.hasMobileInteger(0, pIndices_k, d_k)) {

			generator.nextPermutation(pIndices_k, d_k);

			sum += Math.pow(-1, generator.getMobileIntegerMoves()) * permutationProduct(a_jk, pIndices_k);

		}

		return sum;

	}

	public static double permutationProduct(double[][] a_jk, int[] pIndices_k) {

		double product = 1.0;

		for(int j = 0; j < a_jk.length; j++)
			product *= a_jk[j][pIndices_k[j]];

		return product;

	}

	public static double[][] minor(int k, double[][] a_jk) {

		double[][] b_jk = new double[a_jk.length - 1][a_jk.length - 1];

		for(int m = 0; m < a_jk.length; m++) {

			if(m < k) 
				for(int j = 0; j < b_jk.length; j++)
					b_jk[j][m] = a_jk[j + 1][m];

			else if(m > k) 
				for(int j = 0; j < b_jk.length; j++)
					b_jk[j][m - 1] = a_jk[j + 1][m];				

		}

		return b_jk;

	}

	public static void add(double[][] b_jk, double[][] c_jk, double[][] d_jk) {

		for(int j = 0; j < d_jk.length; j++)
			for(int k = 0; k < d_jk[0].length; k++)
					d_jk[j][k] = b_jk[j][k] + c_jk[j][k];

	}

	public static double[][] add(double[][] a_jk, double[][] b_jk) {

		double[][] c_jk = new double[a_jk.length][a_jk[0].length];

		Matrix.add(a_jk, b_jk, c_jk);

		return c_jk;

	}

	public static double[] add(double[] x_k, double[] y_k) {

		return Matrix.add(new double[][] {x_k}, new double[][] {y_k})[0];

	}

	public static void subtract(double[][] b_jk, double[][] c_jk, double[][] d_jk) {

		for(int j = 0; j < d_jk.length; j++)
			for(int k = 0; k < d_jk[0].length; k++)
					d_jk[j][k] = b_jk[j][k] - c_jk[j][k];

	}

	public static double[][] subtract(double[][] a_jk, double[][] b_jk) {

		double[][] c_jk = new double[a_jk.length][a_jk[0].length];

		Matrix.subtract(a_jk, b_jk, c_jk);

		return c_jk;

	}	

	public static double[] subtract(double[] x_k, double[] y_k) {

		return Matrix.subtract(new double[][] {x_k}, new double[][] {y_k})[0];

	}

	public static void multiply(double[][] b_jk, double[][] c_jk, double[][] d_jk) {

		for(int j = 0; j < d_jk.length; j++)
			for(int k = 0; k < d_jk[0].length; k++)
				for(int m = 0; m < c_jk.length; m++)
					d_jk[j][k] += b_jk[j][m] * c_jk[m][k];

	}

	public static void multiply(double[][] b_jk, double[] x_k, double[] y_k) {

		for(int j = 0; j < b_jk.length; j++)
			for(int k = 0; k < b_jk[0].length; k++)
				y_k[j] += b_jk[j][k] * x_k[k];

	}

	public static double[][] multiply(double[][] a_jk, double[][] b_jk) {

		double[][] c_jk = new double[a_jk.length][a_jk[0].length];

		Matrix.multiply(a_jk, b_jk, c_jk);

		return c_jk;

	}	

	public static double[] multiply(double[][] a_jk, double[] b_k) {

		double[] c_k = new double[a_jk.length];

		Matrix.multiply(a_jk, b_k, c_k);

		return c_k;

	}	

	public static double innerProduct(double[] x_k, double[] y_k) {

		double sum = 0.0;

		for(int k = 0; k < x_k.length; k++)
			sum += x_k[k] * y_k[k];

		return sum;

	}

	public static double bilinearForm(double[] x_k, double[][] a_jk, double[] y_k) {

		double[] z_k = Matrix.multiply(a_jk, y_k);

		return Matrix.innerProduct(x_k, z_k);

	}

	public static void transpose(double[][] b_jk, double[][] t_jk) {

		for(int j = 0; j < t_jk.length; j++)
			for(int k = 0; k < t_jk[0].length; k++)
				t_jk[j][k] = b_jk[k][j];

	}

	public static void transpose(double[][] b_jk) {

		double[][] t_jk = new double[b_jk.length][b_jk[0].length];

		for(int j = 0; j < t_jk.length; j++)
			for(int k = 0; k < t_jk[0].length; k++)
				t_jk[j][k] = b_jk[k][j];

		for(int k = 0; k < t_jk.length; k++)
			System.arraycopy(t_jk[k], 0, b_jk[k], 0, t_jk[k].length);

	}

	public static double[][] transpose(double[][] a_jk, int n, int m) {

		double[][] c_jk = new double[n][n];
		Matrix.transpose(a_jk, c_jk);

		return c_jk;

	}

	public static double[] transpose(double[] x_k, int n, int m) {

		double[] y_k = new double[n * m];

		for(int j = 0; j < n; j++)
			for(int k =0; k < m; k++)
				y_k[j * n + k] = x_k[k * m + j];

		return y_k;

	}

	public static double[] transposeDimensions(double[] a_k, int j, int k, int[] N_k, int nDims) {

		double[] b_k = new double[a_k.length];

 		int[] M_k = swap(N_k, j, k);

		for(int i = 0; i < a_k.length; i++) {

			int[] indices = new int[nDims];
	
			recursiveIndicesFetch(indices, i, nDims, M_k);

			int p = indices[j];

			indices[j] = indices[k];
			indices[k] = p;

			b_k[i] = a_k[fetchListIndex(indices, nDims, N_k)];


		}

		return b_k;

	}

	public static int recursiveProduct(int[] N_k, int k) {

		if(k == 0)
			return N_k[0];

		else 
			return N_k[k] * recursiveProduct(N_k, k - 1);

	}

	public static int[] swap(int[] N_k, int j, int k) {

		int[] M_k = new int[N_k.length];

		for(int i = 0; i < M_k.length; i++) 
			if(i != j && i != k)
				M_k[i] = N_k[i];

		M_k[j] = N_k[k];
		M_k[k] = N_k[j];	

		return M_k;

	}

	public static void recursiveIndicesFetch(int[] indices, int index, int nDims, int[] N_k) {

		int n = product(N_k, nDims - 1);

		int quotient = index / n;
		int modulo = index % n;

		indices[nDims - 1] = quotient; 

		if(nDims > 1)
			recursiveIndicesFetch(indices, modulo, nDims - 1, N_k);

	}

	public static int fetchListIndex(int[] indices, int nDims, int[] N_k) {

		int index = 0;

		for(int i = nDims; i > 0; i--)
			index +=  indices[i - 1] * product(N_k , i - 1);

		return index;

	}

	public static int product(int[] N_k, int index) {

		int product = 1;

		for(int i = index; i > 0; i--)
			product *= N_k[i - 1];

		return product;
	}

	public static double[][] diagonalBlock(double[][] a_jk, int start_index, int stop_index) {

		int n = stop_index - start_index + 1;

		double[][] b_jk = new double[n][n];

		for(int j = 0; j < n; j++)
			for(int k = 0; k < n; k++)
				b_jk[j][k] = a_jk[start_index + j][start_index + k];

		return b_jk;

	}

	public static double[] canonicalBasisVector(double[][] a_jk, int k) {

		double[] e_k = new double[a_jk.length];
			
		e_k[k] = 1.0;

		return e_k;

	}

	public static double[][] identityBlock(int n) {

		double[][] i_jk = new double[n][n];

		for(int j = 0; j < n; j++)
			i_jk[j][j] = 1.0;

		return i_jk;

	}

	public static double norm(double[][] b_jk, int order, int k) {

		double squares = 0.0;

		for(int j = 0; j < b_jk.length; j++)
			squares += Math.pow(b_jk[j][k], 2);

		return Math.pow(squares, 1.0 / order);

	}

	public void set(int j, int k, double val) { this.a_jk[j][k] = val; }

	public double element(int j, int k) { return a_jk[j][k]; }

	public void multiply(double[] v_k, double[] w_k) {

		for(int k = 0; k < a_jk.length; k++)
			for(int j = 0; j < this.a_jk[0].length; j++)
				w_k[k] += this.a_jk[k][j] * v_k[j];

	}

	public void multiply(Matrix matrix2, Matrix product) {

		int rows = this.a_jk.length;
		int columns = matrix2.a_jk[0].length;

		for(int j = 0; j < rows; j++)
			for(int k = 0; k < columns; k++)
				for(int m = 0; m < matrix2.a_jk.length; m++)
					product.a_jk[j][k] += this.a_jk[j][m] * matrix2.a_jk[m][k];

	}

	public void transpose() {

		double[][] t_jk = new double[a_jk.length][a_jk[0].length];

		System.arraycopy(a_jk, 0, t_jk, 0, a_jk.length);

		for(int j = 0; j < t_jk.length; j++)
			for(int k = 0; k < t_jk[0].length; k++)
				a_jk[j][k] = t_jk[k][j];

	}

	public void replicateBlock(Matrix block_jk, int block_i, int block_j) {

		double[][] b_jk = block_jk.getElements();

		int n = b_jk.length;
		int m = b_jk[0].length;

		for(int i = 0; i < n; i++)
			for(int j = 0; j < m; j++)
				a_jk[block_i * n + i ][block_j * m + j] = b_jk[i][j];

	}

	public double[][] getElements() { return a_jk; }

	public void setElements(double[][] a_jk) { this.a_jk = a_jk; }

}