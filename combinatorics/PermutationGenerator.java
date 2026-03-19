package signalprocessing.combinatorics;

public class PermutationGenerator {

	protected int mobileIntegerMoves = 0;

	public PermutationGenerator() {}

	public void nextPermutation(int[] n_k, int[] d_k) {

		int m = mobileIntegerIndex(n_k, d_k);
		int n = n_k[m];

		int adj = adjacentIntegerIndex(m, n_k, d_k);
		swap(n_k, d_k, m, adj);

		updateDirectionVector(n_k, d_k, n);

		mobileIntegerMoves++;

	}

	public boolean hasMobileInteger(int k, int[] n_k, int[] d_k) {

		boolean truth = false;

		while(!truth && k < n_k.length) 
			truth = isMobile(k++, n_k, d_k);

		return truth;


	} 

	public int getMobileIntegerMoves() { return this.mobileIntegerMoves; }

	protected int mobileIntegerIndex(int[] n_k, int[] d_k) {

		int max = -1;

		for(int k = 0; k < n_k.length; k++) {

			if(isMobile(k, n_k, d_k) && (max < 0 || n_k[k] > n_k[max]))
				max = k;
		
		}	

		return max;

	}

	protected boolean isMobile(int k, int[] n_k, int[] d_k) {

		return (k > 0 && d_k[k] == -1 && n_k[k - 1] < n_k[k]) || (k < n_k.length - 1 && d_k[k] == 1 && n_k[k + 1] < n_k[k]);

	}

	protected int adjacentIntegerIndex(int m, int[] n_k, int[] d_k) {

		if(d_k[m] == -1 && m > 0)
			return m - 1;

		else if(d_k[m] ==  1 && m < n_k.length - 1)
			return m + 1;

		else 
			return - 1;	

	}

	protected void swap(int[] n_k, int[] d_k, int m, int p ) {

		int n = n_k[m];
		int d = d_k[m];

		n_k[m] = n_k[p];
		d_k[m] = d_k[p];

		n_k[p] = n;
		d_k[p] = d;		

	}

	protected void updateDirectionVector(int[] n_k, int[] d_k, int n) {

		for(int k = 0; k < n_k.length; k++)
			if(n_k[k] > n)
				d_k[k] *= -1;

	}

}