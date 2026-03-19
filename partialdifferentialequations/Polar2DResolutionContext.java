package signalprocessing.partialdifferentialequations;

public class Polar2DResolutionContext extends ResolutionContext {

	public Polar2DResolutionContext(PartialDifferentialEquation equation, int n_spatialCells, int n_timeCells) {

		super(equation, n_spatialCells, n_timeCells);

	}

	public void accept(ContextVisitorI visitor, double t, Object[] params) { visitor.visit(this, t, params); }

	public double[] fetchCoordinates(int index) {

		double[] coordinates = new double[2];

		int j = index % n_spatialCells;
		int k = index / n_spatialCells;

		coordinates[0] =  (j/ 256.0) * 32.0;
		coordinates[1] =  (k / 256.0) * 2.0 * Math.PI;

		return coordinates;

	}

	public int fetchIndex(int[] coordinates, int dimension) { return 0; }

}