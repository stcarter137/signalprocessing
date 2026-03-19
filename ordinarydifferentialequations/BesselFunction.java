package signalprocessing.ordinarydifferentialequations;

import signalprocessing.computationalstatistics.UnivariateProbabilityDistribution;

public class BesselFunction {

	public static final int BESSEL_FUNCTION_FIRST_KIND = 0x00000C;

	public static final int BESSEL_FUNCTION_SECOND_KIND = 0x00000D;

	public static final int MODIFIED_BESSEL_FUNCTION_FIRST_KIND = 0x00000E;	

	public static final int MODIFIED_BESSEL_FUNCTION_SECOND_KIND = 0x00000F;	

	public static final int DIFFERENTIAL_ORDER_0 = 0x000000;

	public static final int DIFFERENTIAL_ORDER_1 = 0x000001;

	protected int key = BESSEL_FUNCTION_FIRST_KIND;

	protected double[] currentSolution_k;

	protected double[] currentInterval_j;

	public BesselFunction() {}

	public BesselFunction(int key) { this.key = key; }

	public void solveInterval(double t_i, double t_f, double order) {

		this.currentInterval_j = new double[] {t_i, t_f};
		this.currentSolution_k = new double[(int)((t_f - t_i) / ODESystemSolver.DELTA_TIME) + 1]; 

		BesselFunction.solveInterval(this.currentSolution_k, t_i,  t_f, order, this.key);

	}

	public static void solveInterval(double[] x_k, double t_i, double t_f, double order, int besselKey) {

		double[] initialConditions = new double[2];

		initialConditions[0] = BesselFunction.partialSeriesSum(t_i, order, 6, new int[] { besselKey, BesselFunction.DIFFERENTIAL_ORDER_0 });
		initialConditions[1] = BesselFunction.partialSeriesSum(t_i, order, 6, new int[] { besselKey, BesselFunction.DIFFERENTIAL_ORDER_1 });

		HigherOrderODE equation = new HigherOrderODE(new RungeKuttaSystemSolver(), new BesselFunction.BesselIMapping(order, besselKey), initialConditions, t_f);
		
		equation.solution(x_k, t_i, t_f);

	}

	public static double partialSeriesSum(double t, double order, int n, int[] keys) {

		double s = t / 2.0;

		double sum = 0.0;

		for(int k = 0; k < n; k++) {

			double seriesTerm = 0.0;

			if(keys[1] == DIFFERENTIAL_ORDER_0) 
				seriesTerm = Math.pow(s, order + (2 * k)) / (UnivariateProbabilityDistribution.gammaFunction(k + 1) * UnivariateProbabilityDistribution.gammaFunction(order + k + 1));

		   	else if(keys[1] == DIFFERENTIAL_ORDER_1) 
				seriesTerm = ((order + (2 * k)) / 2.0 ) * Math.pow(s, order + (2 * k) - 1) / (UnivariateProbabilityDistribution.gammaFunction(k + 1) * UnivariateProbabilityDistribution.gammaFunction(order + k + 1));

			if(keys[0] == BESSEL_FUNCTION_FIRST_KIND) 
				seriesTerm *= Math.pow(-1, k);

			sum += seriesTerm;

		}

		return sum;

	}	

	public int getCurrentSolutionIndex(double t) {

		double fraction = (t - currentInterval_j[0])  / (currentInterval_j[1] - currentInterval_j[0]);

		return (int)Math.min(fraction * currentSolution_k.length, currentSolution_k.length - 1);

	}

	public double getCurrentSolutionElement(int k) { return currentSolution_k[k]; }

	public int getKey() { return key; }

	public void setKey(int key) { this.key = key; }

	public static class BesselIMapping implements NIntegrationMappingI {

		protected double order;

		protected int besselKey;

		public BesselIMapping(double order, int besselKey) { 

			this.order = order; 

			this.besselKey = besselKey;

		}

		public double[] imap(double t, double[] x_k) {

			double[] y_k = new double[1];

			if(t > 0) {

				double tau = 1.0 / t;
				double discriminant = 1.0; 

				double rho = Math.pow(order / t, 2);

				if(besselKey == BESSEL_FUNCTION_FIRST_KIND )
					discriminant -= rho;	

				else if(besselKey == MODIFIED_BESSEL_FUNCTION_FIRST_KIND )
					discriminant += rho;
		
				if(besselKey == BESSEL_FUNCTION_FIRST_KIND )
					y_k[0] = -discriminant * x_k[0] - tau * x_k[1]; 	

				else if(besselKey == MODIFIED_BESSEL_FUNCTION_FIRST_KIND )
					y_k[0] =  discriminant * x_k[0] - tau * x_k[1]; 	

			}

			return y_k;

		}

		public double[] imap(double[] x_k) { throw new RuntimeException(); }

	}


}