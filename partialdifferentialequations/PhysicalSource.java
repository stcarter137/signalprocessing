package signalprocessing.partialdifferentialequations;

import signalprocessing.matrixanalysis.Matrix;
import java.awt.image.RenderedImage;
import java.awt.image.Raster;

public class PhysicalSource {

	public static interface SourceMapI {

		public static final int TIME_MODULATION_DISABLED = 0x000000;

		public static final int PERIODIC_TIME_MODULATION = 0x00000A;

		abstract public double map(double[] coordinates, double t);

	}

	public static class NullSourceMap implements SourceMapI {

		public NullSourceMap() { super(); }

		public double map(double[] coordinates, double t) { return 0; }

	}

	public static class DampedCosineSourceMap implements SourceMapI {

		protected double[] zeta_k;

		protected double[] eta_k;

		protected double lambda;

		protected double omega;	

		protected double tau;

		public DampedCosineSourceMap(double[] zeta_k, double[] eta_k, double lambda, double omega, double tau) {

			this.zeta_k = zeta_k;
			this.eta_k = eta_k;
			this.lambda = lambda;
			this.omega = omega;
			this.tau = tau;

		}

		//public double map(double[] coordinates, double t) {
//
//			double value = 0.0;

//			try {

//				value = mapWithStoppingTau(coordinates, t);

//			} catch(Exception e) {}

//			return value;

//		}

		//protected double mapWithStoppingTau(double[] coordinates, double t) throws Exception {

		//	if(t > tau)
		//		throw new Exception();

		//	return acceptAndMap(coordinates, t);

		//}

		public double map(double[] coordinates, double t) {

			double source = 0.0;

			if(t < tau) {

				int n_sources = zeta_k.length / 2;		
				double gaussian = 0.0;

				for(int j = 0; j < n_sources; j++) {
				
					double d_squared = 0.0;

					for(int k = 0; k < coordinates.length; k++) {
						d_squared -= Math.pow(coordinates[k] - zeta_k[coordinates.length * j + k], 2) / eta_k[j];
					}

					gaussian += Math.exp(d_squared);

				}

				source = -lambda * gaussian * Math.cos(omega * t);

			}

			return source;

		}

		public double getLambda() { return lambda; }

		public void setLambda(double lambda) { this.lambda = lambda; }

	}

	public static class DampedPolar2DCosineSourceMap implements SourceMapI {

		protected double[] zeta_k;
		protected double[] eta_k;

		protected double lambda;
		protected double omega;	
		protected double tau;

		public DampedPolar2DCosineSourceMap(double[] zeta_k, double[] eta_k, double lambda, double omega, double tau) {

			this.zeta_k = zeta_k;
			this.eta_k = eta_k;
			this.lambda = lambda;
			this.omega = omega;
			this.tau = tau;

		}

		public double map(double[] coordinates, double t) {

			double source = 0.0;

			if(t < tau) {

				int n_sources = zeta_k.length / 2;		

				double gaussian = 0.0;				

				for(int j = 0; j < n_sources; j++) {

					double r  = Math.sqrt(Math.pow(coordinates[0], 2) + Math.pow(zeta_k[2 * j], 2) - 2 * zeta_k[2 * j] * coordinates[0] * Math.cos(coordinates[1] - zeta_k[2 * j + 1]));

					double dsquared = Math.pow(r + .25, 2);


					//double dsquared = Math.pow(coordinates[0] + 0.5, 2);

					gaussian += Math.cos(1.8 * (r + .25) - omega * t) * Math.exp(-dsquared / eta_k[j]) / (r + 0.25);

					//gaussian += Math.exp(-dsquared / eta_k[j]) / (coordinates[0] + 0.5);

				}

				source = -lambda * gaussian;// * Math.cos(.5 * r - omega * t);

			}

			return source;

		}

		public double getLambda() { return lambda; }

		public void setLambda(double lambda) { this.lambda = lambda; }

	}

	public static class GaussianSourceMap implements SourceMapI {

		protected double[] zeta_k;

		protected double[] eta_k;

		protected double lambda;

		public GaussianSourceMap(double[] zeta_k, double[] eta_k, double lambda) {

			this.zeta_k = zeta_k;

			this.lambda = lambda;
			
			this.eta_k = eta_k;

		}

		public double map(double[] coordinates, double t) {

			double d_squared = 0.0;

			for(int k = 0; k < coordinates.length; k++)
					d_squared -= Math.pow(coordinates[k] - zeta_k[k], 2) / eta_k[k];

			return lambda * Math.exp(d_squared);

		}

		public double getLambda() { return lambda; }

		public void setLambda(double lambda) { this.lambda = lambda; }

	}

	public static class ImageSourceMap implements SourceMapI {

		protected ResolutionContext resolutionContext;

		protected double[] sourceData;

		protected double[] omega;

		protected double period;

		protected int timeModulation = SourceMapI.TIME_MODULATION_DISABLED;

		public ImageSourceMap(ResolutionContext resolutionContext, double[] omega, double period) { 

			this.resolutionContext = resolutionContext; 

			this.omega = omega;

			this.period = period;

		}

		public void set(Raster sourceRaster, int index) {

			int width = sourceRaster.getWidth();
			int height = sourceRaster.getHeight();

			double[] sourceData = new double[width * height]; 
			sourceRaster.getSamples(0, 0, width, height, index, sourceData);

			this.sourceData = Matrix.transpose(sourceData, width, height);

		}

		public double map(double[] coordinates, double t) { 

			int[] coordinateIndices = new int[2];

			coordinateIndices[0] = (int)((coordinates[0] / omega[1]) * resolutionContext.n_spatialCells);
			coordinateIndices[1] = (int)((coordinates[1] / omega[2]) * resolutionContext.n_spatialCells);

			int index = resolutionContext.fetchIndex(coordinateIndices, 2); 

			double f = sourceData[index];

			if(timeModulation == SourceMapI.PERIODIC_TIME_MODULATION)
				f *= Math.sin(t / period);

			return f;

		}

	} 

	public static class GaussianCurveSourceMap implements SourceMapI {

		protected double[] zeta_k;

		protected double[] eta_k;

		protected double lambda;

		protected int direction;

		public GaussianCurveSourceMap(double[] zeta_k, double[] eta_k, double lambda, int direction) {

			this.zeta_k = zeta_k;
			this.eta_k = eta_k;

			this.lambda = lambda;
			this.direction = direction;

		}

		public double map(double[] coordinates, double t) {

			double d_squared = -Math.pow(coordinates[direction] - zeta_k[direction], 2) / eta_k[direction];

			return lambda * Math.exp(d_squared);

		}

	}

}

