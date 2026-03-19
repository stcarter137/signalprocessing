package signalprocessing.imaging.builders;

import signalprocessing.interpolation.PolynomialInterpolator;

abstract public class PixelInterpolationStrategy {

	protected int numDerivatives;
	protected int key;

	protected PixelInterpolationStrategy(int numDerivatives, int key) {

		this.numDerivatives = numDerivatives;
		this.key = key;

	}

	public static PixelInterpolationStrategy getInstance(int type) {

		if(type == FilteringPreferences.LAGRANGE_INTERPOLATION)
			return new LagrangePixelInterpolationStrategy();

		else if(type == FilteringPreferences.BICUBIC_HERMITE_INTERPOLATION)
			return new BicubicHermitePixelInterpolationStrategy();

		else if(type == FilteringPreferences.NEAREST_NEIGHBOR_INTERPOLATION)
			return new NearestNeighborPixelInterpolationStrategy();

		throw new RuntimeException();

	}

	public void interpolatePixel(double[] pixel, double x, double y, java.awt.image.Raster sourceRaster, int polynomialDegree) {

		int numBands = sourceRaster.getNumBands();

		double[] xpoints = new double[polynomialDegree + 1];
		double[] ypoints = new double[polynomialDegree + 1];

		double[][][] interpolationSamples = new double[polynomialDegree + 1][polynomialDegree + 1][numBands];

		setInterpolationGridPoints(x, y, xpoints, ypoints);
		setInterpolationSamples(xpoints, ypoints, sourceRaster, interpolationSamples);

		for(int k = 0; k < numBands; k++)
			interpolateBand(pixel, x, y, xpoints, ypoints, interpolationSamples, k);

	}

	public void interpolateBand(double[] pixel, double x, double y, double[] xpoints, double[] ypoints, double[][][] interpolationSamples, int index) {

		PolynomialInterpolator interpolator = new PolynomialInterpolator();

		int polynomialDegree = xpoints.length - 1;
		int numDerivatives = 1;

		double[] colorsX = new double[polynomialDegree + 1];

		for(int k = 0; k < colorsX.length; k++) {

			double[] interpolatedColors = new double[polynomialDegree + 1];

			for(int j = 0; j < interpolatedColors.length; j++)
				interpolatedColors[j] = interpolationSamples[k][j][index];

			colorsX[k] = interpolator.interpolate(x, xpoints, interpolatedColors, this.numDerivatives, (polynomialDegree + 1) / this.numDerivatives, this.key);

		}

		pixel[index] = Math.max(Math.min(interpolator.interpolate(y, ypoints, colorsX, 2, 2, this.key), 255.0), 0.0);

	}

	abstract public void setInterpolationSamples(double[] xpoints, double[] ypoints, java.awt.image.Raster sourceRaster, double[][][] interpolationSamples);

	abstract public void setInterpolationGridPoints(double x, double y, double[] xpoints, double[] ypoints);

}