package signalprocessing.imaging.builders;

import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;

public class StereographicProjector extends SphericalProjector {

	public StereographicProjector() { super(); }

	public void project(double x, double y, Raster sourceRaster, Raster destinationRaster, FilteringPreferences preferences) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

		int normalizationFactor = Math.min(width, height);

		double u = (2 * x - width) / normalizationFactor;
		double v = (2 * y - height) / normalizationFactor;

		double radius = preferences.getStereographicProjectionRadius();
		double zenith = preferences.getStereographicProjectionZenith();

		int parity = preferences.getStereographicProjectionParity();

		double radiusSquared = Math.pow(radius, 2);
	    double powerSumEven = Math.pow(u, 2) + Math.pow(v, 2) + radiusSquared;
	    double powerSumOdd = powerSumEven - 2 * radiusSquared;

		double[] surfaceCoordinates = new double[3];

		surfaceCoordinates[0] = (2 * u  * radiusSquared)  / powerSumEven;
		surfaceCoordinates[1] = (2 * v * radiusSquared) / powerSumEven;
		surfaceCoordinates[2] = parity * (radius * powerSumOdd / powerSumEven);

		double[] sphericalCoordinates = new double[2];
		computeSphericalCoordinates(radius, surfaceCoordinates, sphericalCoordinates, new int[] {0, 1, 2});

		double[] pixelCoordinates = new double[2];
		computePixelCooridinates(width, height, zenith, 2.0 * Math.PI, sphericalCoordinates, pixelCoordinates);

		int numBands = sourceRaster.getNumBands();

		SampleModel sourceSampleModel = sourceRaster.getSampleModel();
		DataBuffer sourceDataBuffer = sourceRaster.getDataBuffer();

		SampleModel destinationSampleModel = destinationRaster.getSampleModel();
		DataBuffer destinationDataBuffer = destinationRaster.getDataBuffer();

		for(int i = 0; i < numBands; i++) {

			int sample = sourceSampleModel.getSample((int)pixelCoordinates[0], (int)pixelCoordinates[1], i, sourceDataBuffer);

			destinationDataBuffer.setElem(numBands * width * (int)y + numBands * (width - (int)x) + i, sample);


		}

	}

}
