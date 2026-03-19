package signalprocessing.imaging.builders;

import java.awt.image.Raster;
import java.awt.image.DataBuffer;
import signalprocessing.interpolation.PolynomialInterpolator;

public class LagrangePixelInterpolationStrategy extends PixelInterpolationStrategy {

	public LagrangePixelInterpolationStrategy() { super(1, PolynomialInterpolator.LAGRANGE_POLYNOMIAL_INTERPOLATION); }

	public void setInterpolationGridPoints(double x, double y, double[] xpoints, double[] ypoints) {

		int polynomialDegree = xpoints.length - 1;

		for(int k = 0; k < xpoints.length; k++) {

			xpoints[k] = Math.floor(x) - (polynomialDegree - 1) / 2 + k;
			ypoints[k] = Math.floor(y) - (polynomialDegree - 1) / 2 + k;

		}

	}

	public void setInterpolationSamples(double[] xpoints, double[] ypoints, Raster sourceRaster, double[][][]interpolationSamples) {

		int rasterWidth = sourceRaster.getWidth();
		int polynomialDegree = xpoints.length - 1;

		int size = xpoints.length * ypoints.length;
		int gridWidth = xpoints.length;

		DataBuffer dataBuffer = sourceRaster.getDataBuffer();

		for(int l = 0; l < size;  l++) {

			int j = l % gridWidth;
			int k = l / gridWidth;

			int n = interpolationSamples[k][j].length;

			try { 

				for(int i = 0; i < n; i++) 
					interpolationSamples[k][j][i] = dataBuffer.getElem(n * rasterWidth * (int)ypoints[k] + n * (int)xpoints[j] + i);

			} catch(Exception e) {}

		}

	}

}
