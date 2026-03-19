package signalprocessing.imaging.builders;

abstract public class SphericalProjector implements ProjectorI {

	protected SphericalProjector() {}

	public void computeSphericalCoordinates(double radius, double[] surfaceCoordinates, double[] coordinates , int[] indices) {

		coordinates[0] = Math.acos(surfaceCoordinates[indices[2]] / radius);
		coordinates[1] = Math.atan((surfaceCoordinates[indices[1]] / surfaceCoordinates[indices[0]]));

		if(surfaceCoordinates[indices[0]] == 0.0 && surfaceCoordinates[indices[1]] > 0.0)
			coordinates[1] = Math.PI / 2.0;

		else if(surfaceCoordinates[indices[0]] == 0.0 && surfaceCoordinates[indices[1]] < 0.0)
			coordinates[1] = 3.0 * Math.PI / 2.0;

		else if(surfaceCoordinates[indices[1]] == 0.0 && surfaceCoordinates[indices[0]] < 0.0)
			coordinates[1] = Math.PI;

		else if(surfaceCoordinates[indices[0]] < 0.0 && surfaceCoordinates[indices[1]] > 0.0)
			coordinates[1] = Math.PI + coordinates[1];

		else if(surfaceCoordinates[indices[0]] < 0.0 && surfaceCoordinates[indices[1]] < 0.0)
			coordinates[1] = Math.PI + coordinates[1];

		else if(surfaceCoordinates[indices[0]] > 0.0 && surfaceCoordinates[indices[1]] < 0.0)
			coordinates[1] = 2 * Math.PI + coordinates[1];

	}

	public void computePixelCooridinates(double width, double height, double deltaPhi, double deltaTheta, double[] sphericalCoordinates, double[] pixelCoordinates) {

		pixelCoordinates[0] = (sphericalCoordinates[1] / deltaTheta) * width;
		pixelCoordinates[1] = (sphericalCoordinates[0] / deltaPhi) * height;

	}

}