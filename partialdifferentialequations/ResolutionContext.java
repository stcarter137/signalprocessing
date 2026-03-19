package signalprocessing.partialdifferentialequations;

abstract public class ResolutionContext extends PartialDifferentialEquationContext {

	protected int n_spatialCells;
	protected int n_timeCells;

	protected ResolutionContext(PartialDifferentialEquation equation, int n_spatialCells, int n_timeCells) {

		super(equation);

		this.n_spatialCells = n_spatialCells;
		this.n_timeCells = n_timeCells;

	}

	abstract public double[] fetchCoordinates(int index);

	abstract public int fetchIndex(int[] coordinates, int dimension); 

	public int getNSpatialCells() { return n_spatialCells; }

	public int getNTimeCells() { return n_timeCells; }

	public void setNSpatialCells(int n_spatialCells) { this.n_spatialCells = n_spatialCells; }

	public void setNTimeCells(int n_timeCells) { this.n_timeCells = n_timeCells; }

}



