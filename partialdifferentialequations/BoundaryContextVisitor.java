package signalprocessing.partialdifferentialequations;

abstract public class BoundaryContextVisitor implements ContextVisitorI {

	protected BoundaryContextVisitor() {}

	protected void fetchNextBoundaryCell(int[] boundaryIndices, int dimensionJ, int dimensionK, int numCells) {

	 	if(dimensionJ == dimensionK)
			dimensionJ--;

		if(boundaryIndices[dimensionJ] < numCells - 1)
			 boundaryIndices[dimensionJ]++;

		else {

			boundaryIndices[dimensionJ] = 0;
			fetchNextBoundaryCell(boundaryIndices, dimensionJ - 1, dimensionK, numCells);

		}

	}

	protected boolean boundaryStop(int[] boundaryIndices, int dimensionK, int numCells) {

		for(int k = 0; k < boundaryIndices.length; k++)
			if(k != dimensionK && boundaryIndices[k] < numCells - 1)
				return false;

		return true;

	}

}