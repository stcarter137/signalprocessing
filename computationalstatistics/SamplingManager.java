package signalprocessing.computationalstatistics;

import java.awt.geom.Rectangle2D;

public class SamplingManager {

	public static final int ZERO_MEAN_NORMALIZATION = 0xAAAFBB;

	public SamplingManager() {}

	static public double mean(double[] sample) {

		double sum = 0;

		for(double z : sample)
			sum += z;

		return sum /= sample.length;

	}	

	static public double[] mean(Object[] sampleCollection) {

		double[] means = new double[sampleCollection.length];

		for(int k = 0; k < means.length; k++) {

			means[k] = SamplingManager.mean((double[])sampleCollection[k]);

		}

		return means;

	}

	static public double mean(double[] sample, int width, int height, Rectangle2D.Double bounds) {

		int x = (int)bounds.getX();
		int y = (int)bounds.getY();

		int windowWidth = (int)bounds.getWidth();
		int windowHeight = (int)bounds.getHeight();

		double[] windowSample = new double[windowWidth * windowHeight];

		for(int m = 0; m < windowSample.length; m++) {

			try {

				int j = x + (m % windowWidth);
				int k = y + (m / windowHeight);

				windowSample[m] = sample[width * k + j];  

			} catch(Exception e) {}

		}

		return SamplingManager.mean(windowSample);

	}

	static public double[] mean(Object[] sampleCollection, int[] widths, int[] heights, Rectangle2D.Double[] boundaryRectangles) {

		double[] means = new double[sampleCollection.length];

		for(int k = 0; k < means.length; k++) {

			means[k] = SamplingManager.mean((double[])sampleCollection[k], widths[k], heights[k], boundaryRectangles[k]);

		}

		return means;
	
	}

	static public double variance(double[] sample) {

		double mean = SamplingManager.mean(sample);

		double s_squared = 0.0;

		for(double z : sample) {

			s_squared += Math.pow(z - mean, 2);
		
		}

		return s_squared / sample.length ;

	}

	static public double[] variance(Object[] sampleCollection) {

		double[] variances = new double[sampleCollection.length];

		for(int k = 0; k < variances.length; k++) {

			variances[k] = SamplingManager.variance((double[])sampleCollection[k]);

		}

		return variances;

	}

	static public double variance(double[] sample, int width, int height, Rectangle2D.Double bounds) {

		int x = (int)bounds.getX();
		int y = (int)bounds.getY();

		int windowWidth = (int)bounds.getWidth();
		int windowHeight = (int)bounds.getHeight();

		double[] windowSample = new double[windowWidth * windowHeight];

		for(int m = 0; m < windowSample.length; m++) {

			try {

				int j = x + (m % windowWidth);
				int k = y + (m / windowHeight);

				windowSample[m] = sample[width * k + j];  

			} catch(Exception e) {}

		}

		return SamplingManager.variance(windowSample);

	}

	static public double[] variance(Object[] sampleCollection, int[] widths, int[] heights, Rectangle2D.Double[] boundaryRectangles) {

		double[] variances = new double[sampleCollection.length];

		for(int k = 0; k < variances.length; k++) {

			variances[k] = SamplingManager.variance((double[])sampleCollection[k], widths[k], heights[k], boundaryRectangles[k]);

		}

		return variances;
	
	}

	static public double maximum(double[] sample) {

		double max = sample[0];

		for(int k = 1; k < sample.length; k++) {
			
			if(sample[k] > max) 
				max = sample[k];

		}

		return max;

	}

	static public double minimum(double[] sample) {

		double min= sample[0];

		for(int k = 1; k < sample.length; k++) {
			
			if(sample[k]< min) 
				min = sample[k];

		}

		return min;

	}

	static public double maximum(double[][] sample) {

		double max = sample[0][0];

		for(int k = 1; k < sample[0].length; k++) {
			
			if(sample[0][k] < max)
				max = sample[0][k];
		
		}

		for(int j = 1; j < sample.length; j++) {
			for(int k = 0; k < sample[j].length; k++) {

				if(sample[j][k] > max)
					max = sample[j][k];

			}

		}

		return max;

	}

	static public double minimum(double[][] sample) {

		double min = sample[0][0];

		for(int k = 1; k < sample[0].length; k++) {
			
			if(sample[0][k] < min)
				min = sample[0][k];
		
		}

		for(int j = 1; j < sample.length; j++) {
			for(int k = 0; k < sample[j].length; k++) {

				if(sample[j][k] > min)
					min = sample[j][k];

			}

		}

		return  min;

	}

	static public int maximumIndex(double[] sample) {

		int maxIndex = 0;

		double max = sample[0];

		for(int k = 1; k < sample.length; k++) {
			
			if(sample[k] > max) {

				maxIndex = k;

				max = sample[maxIndex];

			}
		}

		System.out.println(max);

		return maxIndex;

	}

	static int[] maximumIndex(Object[] sampleCollection) {

		int[] maxi = new int[sampleCollection.length];

		for(int k = 0; k < maxi.length; k++) {

			maxi[k] = maximumIndex((double[])sampleCollection[k]);

		}

		return maxi;

	}
/*
	static public void sampleNormalization(double[] sample, int key) {

		double sigma = Math.sqrt(512 * 512);//variance(sample));

		if(key == SamplingManager.ZERO_MEAN_NORMALIZATION) {

			double mean = mean(sample);

			for(int k = 0; k < sample.length; k++) {

				sample[k] -= mean; 

			}

		}
		
		for(int k = 0; k < sample.length; k++) {

			sample[k] /= sigma;

		}

	}

	static public void sampleNormalization(Object[] sampleCollection, int key) {

		for(Object obj : sampleCollection) {

			SamplingManager.sampleNormalization((double[])obj, key);

		}

	}
*/
}
