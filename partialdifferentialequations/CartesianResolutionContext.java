package signalprocessing.partialdifferentialequations;

public class CartesianResolutionContext extends ResolutionContext {

	public CartesianResolutionContext(PartialDifferentialEquation equation, int n_spatialCells, int n_timeCells) {

		super(equation, n_spatialCells, n_timeCells);

	}		

	public void accept(ContextVisitorI visitor, double t, Object[] params) { visitor.visit(this, t, params); }

	public double fetchBoundaryLimit(double[][] boundaryFunction, double t) { return 0.0; }

	public boolean isBoundaryPoint(int index) {

		double[] coordinates = this.fetchCoordinates(index);

		boolean truth = false;

		for(int k = 0; k < coordinates.length; k++)
			if(coordinates[k] == 0 || coordinates[k] == n_spatialCells - 1)
				truth = true;

		return truth;

	}

	public int fetchIndex(int[] coordinates, int dimension) {

		int index = 0;

		for(int i = dimension; i > 0; i--)
			index +=  coordinates[i - 1] * (int)Math.pow(n_spatialCells, i - 1);

		return index;

	}

	public double[] fetchCoordinates(int index) {

		int dimension = equation.omega.length - 1;

		double[] coordinates = new double[dimension];

		recursiveCoordinateFetch(coordinates, index, dimension);

		for(int k = 0; k < coordinates.length; k++)
			coordinates[k] *= (equation.omega[k + 1] / n_spatialCells);

		return coordinates;

	}

	public void recursiveCoordinateFetch(double[] coordinates, int index, int dimension) {

		int n = (int)Math.pow(n_spatialCells, dimension - 1);

		int quotient = index / n;
		int modulo = index % n;

		coordinates[coordinates.length - dimension] = quotient;

		if(dimension > 1)
			recursiveCoordinateFetch(coordinates, modulo, dimension - 1);

	}

}



