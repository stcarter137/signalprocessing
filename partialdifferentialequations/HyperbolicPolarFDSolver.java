package signalprocessing.partialdifferentialequations;

public class HyperbolicPolarFDSolver extends HyperbolicPDESolver {

	public HyperbolicPolarFDSolver() { super(); }

	public void solve(PartialDifferentialEquation equation, double[] x_k, double t) { 


		finiteDifferences(equation, new Object[]{x_k, new double[x_k.length], new double[x_k.length]}, t); 



		for(int k =0; k < 256; k++) {

			double angleZero = x_k[k];
			double angleTwoPi = x_k[255 * 256 + k];

			System.out.println(angleZero + ", " + angleTwoPi);
		}

		//double[] pdata = equation.getInitialFunction();

		//for(int k =0; k < x_k.length; k++)
		//	System.out.println(x_k[k]);


	}

	public void finiteDifferences(PartialDifferentialEquation equation, Object[] params, double t) {

		HyperbolicPDE hyperbolicEquation = (HyperbolicPDE)equation;

		PhysicalSource.SourceMapI sourceMap = hyperbolicEquation.getSourceMap();

		double[] x_k = (double[])params[0];
		double[] u_k = (double[])params[1];
		double[] v_k = (double[])params[2];

		Polar2DResolutionContext resolutionContext = (Polar2DResolutionContext)createResolutionContext(equation, x_k, t);

		int n_spatialCells = 256;//resolutionContext.getNSpatialCells();
		int n_timeCells = resolutionContext.getNTimeCells();

		double[] h_k = new double[hyperbolicEquation.omega.length];
		double[] s_k = new double[hyperbolicEquation.omega.length];

		resolutionContext.accept(new HyperbolicContextVisitor(), t, new Object[]{h_k, s_k});	

		for(int j = 0; j < u_k.length; j++)
			u_k[j] = hyperbolicEquation.initialFunction[j];

		for(int j = 0; j < v_k.length; j++)
			v_k[j] = u_k[j] - PartialDifferentialEquationSolver.DELTA_TIME * equation.initialPartialT[j];

		for(int m = 0; m < n_timeCells; m++)  {

			for(int j = 0; j < x_k.length; j++) 
				HyperbolicPolarFDSolver.convolutionIteration(hyperbolicEquation, x_k, u_k, s_k, h_k, j, n_spatialCells);
			
			for(int j = 0; j <  x_k.length; j++) 
				x_k[j] -= (v_k[j] + Math.pow(PartialDifferentialEquationSolver.DELTA_TIME, 2) * sourceMap.map(resolutionContext.fetchCoordinates(j), m * PartialDifferentialEquationSolver.DELTA_TIME));
			
			resolutionContext.accept(new NeumannBoundaryContextVisitor(), t, new Object[] {x_k, u_k, s_k, h_k});

			for(int j = 0; j < v_k.length; j++)
				v_k[j] = u_k[j];

			for(int j = 0; j < u_k.length;j++)
				u_k[j] = x_k[j];

		}


	}

	protected static void convolutionIteration(HyperbolicPDE equation, double[] x_k, double[] u_k, double[] s_k, double[] h_k, int j, int n_spatialCells) {


		int radialIndex = j % n_spatialCells;
		int angularIndex = j / n_spatialCells;

		double radialTermPhi = s_k[2] * Math.pow((radialIndex + 0.25) * h_k[1], -2);

		double radialTermTau = s_k[1] * (radialIndex + 0.75) / (radialIndex + 0.25);
		double radialTermRho = s_k[1] * (radialIndex - 0.25) / (radialIndex + 0.25);

		int N = n_spatialCells * n_spatialCells;

		x_k[j] = (2 - radialTermTau -  radialTermRho - 2 * radialTermPhi) * u_k[j];

		if(radialIndex < n_spatialCells - 1)
			x_k[j] += radialTermTau * u_k[j + 1];		

		if(radialIndex > 0)
			x_k[j] += radialTermRho * u_k[j - 1];		

		if(angularIndex < n_spatialCells - 1)
		 	x_k[j] += radialTermPhi * u_k[j + n_spatialCells];

		if(angularIndex > 0)	
			x_k[j] += radialTermPhi * u_k[j - n_spatialCells];		

/*

		double p = -2 * u_k[j];
		double q = p;

		if(radialIndex < n_spatialCells - 1)
			p += (1 + 1 / (j + .5)) * u_k[j + 1];

		if(radialIndex > 0)
			p += (1 - 1 / (j + .5)) * u_k[j - 1];	

		if(angularIndex < n_spatialCells - 1)
			q +=  u_k[j + n_spatialCells];	

		if(angularIndex > 0)
			q +=  u_k[j - n_spatialCells];	

		x_k[j] = 2 * u_k[j] + s_k[1] * p + (s_k[2] / Math.pow((j + 0.5) * h_k[1], 2)) * q;
*/

/*
		double radialOffset = radialIndex + 0.5;
		double radialTermAlpha = s_k[1] * (1 + (1 / radialOffset));
		double radialTermBeta = s_k[2] / Math.pow(radialOffset * h_k[1], 2);	

		x_k[j] = 2.0 * (1 - s_k[1] - radialTermBeta) * u_k[j];	

		if(radialIndex < n_spatialCells - 1)
			x_k[j] += radialTermAlpha * u_k[j + 1];

		if(radialIndex > 0)
			x_k[j] += ((s_k[1] + radialTermAlpha) / 2) * u_k[j - 1];

		if(angularIndex < n_spatialCells - 1)
			x_k[j] += radialTermBeta * u_k[j + n_spatialCells];

		if(angularIndex > 0)
			x_k[j] += radialTermBeta * u_k[j - n_spatialCells];
		*/




		//int block_n = (int)Math.pow(n_spatialCells, dimension - 1);

		//int blockIndex_j =  j / block_n;
		//int subBlockIndex_j = j % block_n;

		//if(blockIndex_j > 0)
		//	x_k[m + j] += u_k[m + (blockIndex_j - 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		//if(blockIndex_j < n_spatialCells - 1)
		//	x_k[m + j] += u_k[m + (blockIndex_j + 1) * block_n + subBlockIndex_j] * s_k[s_k.length - dimension];

		//if(dimension > 1)
		//	HyperbolicFiniteDifferencesSolver.convolutionIteration(equation, x_k, u_k, s_k, m + blockIndex_j * block_n, subBlockIndex_j, n_spatialCells, dimension - 1);

	}

}