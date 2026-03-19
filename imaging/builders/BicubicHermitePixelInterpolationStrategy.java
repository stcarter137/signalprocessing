package signalprocessing.imaging.builders;

import java.awt.image.Raster;
import java.awt.image.DataBuffer;
import signalprocessing.interpolation.PolynomialInterpolator;

public class BicubicHermitePixelInterpolationStrategy extends PixelInterpolationStrategy {

	public BicubicHermitePixelInterpolationStrategy() { super(2, PolynomialInterpolator.HERMITE_POLYNOMIAL_INTERPOLATION); }

	public void setInterpolationGridPoints(double x, double y, double[] xpoints, double[] ypoints) {

		int median = xpoints.length / 2;

		for(int k = 0; k < xpoints.length; k++) {

			xpoints[k] = Math.floor(x) + k / median;
			ypoints[k] = Math.floor(y) + k / median;

		}

	}

	public void setInterpolationSamples(double[] xpoints, double[] ypoints, java.awt.image.Raster sourceRaster, double[][][] interpolationSamples) {

		setZerothDifferentialInterpolationSamples(0, xpoints, ypoints, sourceRaster, interpolationSamples[0]);
		setZerothDifferentialInterpolationSamples(2, xpoints, ypoints, sourceRaster, interpolationSamples[2]);

		setFirstDifferentialInterpolationSamples(0, xpoints, ypoints, sourceRaster, interpolationSamples[1]);
		setFirstDifferentialInterpolationSamples(2, xpoints, ypoints, sourceRaster, interpolationSamples[3]);

	}

	protected void setZerothDifferentialInterpolationSamples(int position, double[] xpoints, double[] ypoints, java.awt.image.Raster sourceRaster, double[][] interpolationSamples) {

		int width = sourceRaster.getWidth();
		int numBands = sourceRaster.getNumBands();

		double[] dx0 = new double[numBands];
		double[] dx1 = new double[numBands];

		DataBuffer dataBuffer = sourceRaster.getDataBuffer();

		for(int i = 0; i < numBands; i++) { 
			
			try { interpolationSamples[0][i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * (int)xpoints[0] + i); } catch(Exception e) {}
			try { interpolationSamples[2][i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * (int)xpoints[2] + i); } catch(Exception e) {}

		}

		for(int i = 0; i < numBands; i++) {

			try { dx0[i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * ((int)xpoints[0] - 1)+ i); } catch(Exception e) {}
			try { dx1[i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * ((int)xpoints[0] + 1)+ i); } catch(Exception e) {}

		}

		for(int k = 0; k < numBands; k++) {

			interpolationSamples[1][k] = (interpolationSamples[2][k] - dx0[k]) / 2.0f;
			interpolationSamples[3][k] = (dx1[k] - interpolationSamples[0][k]) / 2.0f;

		}

	}

	protected void setFirstDifferentialInterpolationSamples(int position, double[] xpoints, double[] ypoints, java.awt.image.Raster sourceRaster, double[][] interpolationSamples) {

		int width = sourceRaster.getWidth();
		int numBands = sourceRaster.getNumBands();

		double[] dy00 = new double[numBands];
		double[] dy01 = new double[numBands];

		double[] dy10 = new double[numBands];
		double[] dy11 = new double[numBands];

		DataBuffer dataBuffer = sourceRaster.getDataBuffer();

		for(int i = 0; i < numBands; i++) {

			try { interpolationSamples[0][i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * (int)xpoints[0] + i); } catch(Exception e) {}
			try { interpolationSamples[2][i] = dataBuffer.getElem(numBands * width * (int)ypoints[position] + numBands * (int)xpoints[2] + i); } catch(Exception e) {}

		}

		for(int i = 0; i < numBands; i++) {

			try { dy00[i] = dataBuffer.getElem(numBands * width * ((int)ypoints[position] - 1) + numBands * (int)xpoints[0] + i); } catch(Exception e) {}
			try { dy01[i] = dataBuffer.getElem(numBands * width * ((int)ypoints[position] + 1) + numBands * (int)xpoints[0] + i); } catch(Exception e) {}

		}

		for(int i = 0; i < numBands; i++) {

			try { dy10[i] = dataBuffer.getElem(numBands * width * ((int)ypoints[position] - 1) + numBands * (int)xpoints[2] + i); } catch(Exception e) {}
			try { dy11[i] = dataBuffer.getElem(numBands * width * ((int)ypoints[position] + 1) + numBands * (int)xpoints[2] + i); } catch(Exception e) {}

		}

		for(int k = 0; k < numBands; k++) {

			interpolationSamples[1][k] = dy01[k] - 2.0f * interpolationSamples[0][k] + dy00[k];
			interpolationSamples[3][k] = dy11[k] - 2.0f * interpolationSamples[2][k] + dy10[k];

			interpolationSamples[0][k] = (dy01[k] - dy00[k]) / 2.0f;
			interpolationSamples[2][k] = (dy11[k] - dy10[k]) / 2.0f;

		}

	}

}
