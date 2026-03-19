package signalprocessing.imaging.builders;

import java.awt.image.Raster;
import java.awt.image.DataBuffer;
import signalprocessing.interpolation.PolynomialInterpolator;

public class NearestNeighborPixelInterpolationStrategy extends PixelInterpolationStrategy {

	public NearestNeighborPixelInterpolationStrategy() { super(0, PolynomialInterpolator.CONSTANT_INTERPOLATION); }

	public void interpolatePixel(double[] pixel, double x, double y, Raster sourceRaster, int polynomialDegree) { 

		int width = sourceRaster.getWidth();
		int numBands = sourceRaster.getNumBands();

		DataBuffer dataBuffer = sourceRaster.getDataBuffer();

		for(int i = 0; i < numBands; i++)
			pixel[i] = dataBuffer.getElem(numBands * width * (int)y + numBands * (int)x + i); 

	}

	public void setInterpolationSamples(double[] xpoints, double[] ypoints, java.awt.image.Raster sourceRaster, double[][][] interpolationSamples) {}

	public void setInterpolationGridPoints(double x, double y, double[] xpoints, double[] ypoints) {}


}