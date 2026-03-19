package signalprocessing.imaging.builders;

import signalprocessing.computationalstatistics.SamplingManager;
import signalprocessing.partialdifferentialequations.PhysicalSource;
import signalprocessing.partialdifferentialequations.PhysicalSource.SourceMapI;
//import signalprocessing.computationalstatistics.DirichletDistribution;
//import signalprocessing.computationalstatistics.Simplex;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.SampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.ComponentColorModel;
import java.awt.image.ColorModel;
import java.awt.image.RenderedImage;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.Color;
import java.awt.color.ColorSpace;
import java.awt.image.PixelInterleavedSampleModel;

public class PhysicalSourceMapper implements DataMapperI  {

	public static int BLOCK_SIZE = 2;

	protected int[] colors;

	protected SourceMapI sourceMap;

	protected CoordinateSystemI coordinateSystem;

	public PhysicalSourceMapper(int coordinateSystemKey, int[] colors, SourceMapI sourceMap) {

		this.colors = new int[3];

		this.colors[0] = colors[0];
		this.colors[1] = colors[1];
		this.colors[2] = colors[2]; 

		if(coordinateSystemKey == DataMapperI.CARTESIAN_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new CartesianCoordinateSystem();

		else if(coordinateSystemKey == DataMapperI.BARYCENTRIC_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new BarycentricCoordinateSystem();

		this.sourceMap = sourceMap;

	}

	
	public RenderedImage mapDataToImage(double[] data, int width, int height) {

		System.out.println(this);

		int[] offsets = new int[3];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;	

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, 3, 3 * width, offsets);			
		DataBufferByte destinationBuffer = new DataBufferByte(3 * width * height, 1);
		WritableRaster destinationRaster = Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0));

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, new int[] {8, 8, 8}, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		RectangularImage image =  new RectangularImage(destinationColorModel, destinationRaster, false, null);

		double[] extrema = new double[2];
		//java.util.Arrays.sort(data)

		java.util.DoubleSummaryStatistics stats = java.util.Arrays.stream(data).summaryStatistics();

		extrema[0] = stats.getMin();;//dataStream.min().getAsDouble();
		extrema[1] = stats.getMax();//dataStream.max().getAsDouble();

		this.coordinateSystem.set(image, data, extrema);

		return image;

	}

	public CoordinateSystemI getCoordinateSystem() { return coordinateSystem; }

	public void setCoordinateSystem(CoordinateSystemI coordinateSystem) { this.coordinateSystem = coordinateSystem; }

	public class CartesianCoordinateSystem implements CoordinateSystemI {

		public CartesianCoordinateSystem() {}

		public void set(RenderedImage image, double[] data, double[] extrema) {

			//double lambda = ((PhysicalSource.DampedCosineSourceMap)sourceMap).getLambda();

			int width = image.getWidth();
			int height = image.getHeight();	

			SampleModel destinationModel = ((RectangularImage)image).getSampleModel();
			DataBuffer destinationBuffer = ((RectangularImage)image).getRaster().getDataBuffer();

			for(int k = 0; k < height; k++) {
				for(int j = 0; j < width; j++) { 

					int wj = (j / BLOCK_SIZE) * BLOCK_SIZE;
					int wk = (k / BLOCK_SIZE) * BLOCK_SIZE;

					double f = (data[width * wj + wk] - extrema[0]) / (.7 * (extrema[1] - extrema[0]));

					destinationModel.setSample(j, k, 0,  255 * Math.min(f, 1.0), destinationBuffer);
					destinationModel.setSample(j, k, 1,  0 * Math.min(f, 1.0), destinationBuffer);
					destinationModel.setSample(j, k, 2,  0 * Math.min(f, 1.0), destinationBuffer);

					//destinationModel.setSample(j, k, 0,  colors[0] * Math.min(data[width * wj + wk] / lambda, 1.0),  destinationBuffer);
					//destinationModel.setSample(j, k, 1,  colors[1] * Math.min(data[width * wj + wk] / lambda, 1.0),  destinationBuffer);
					//destinationModel.setSample(j, k, 2,  colors[2] * Math.min(data[width * wj + wk] / lambda, 1.0),  destinationBuffer);

				}
		
			}

		}

	}

	public class BarycentricCoordinateSystem implements CoordinateSystemI {

		public final double offsetY = .5 - 2.0 * Math.sqrt(3) / 9.0;

		public final double offsetX = .5 - (1.0 - 2.0 * offsetY) / (Math.sqrt(3));		

		protected double[] xpoints = new double[] { offsetX, 1.0 - offsetX, 0.5 };
		
		protected double[] ypoints = new double[] { 1.0 - offsetY, 1.0 - offsetY, offsetY };
			
		protected double[] zpoints = new double[] { 0.0, 0.0, 0.0 };

		public BarycentricCoordinateSystem() {}

		public void set(RenderedImage image, double[] data, double[] extrema) {

			double lambda = ((PhysicalSource.GaussianSourceMap)sourceMap).getLambda();

			int width = image.getWidth();
			int height = image.getHeight();

			SampleModel destinationModel = ((RectangularImage)image).getSampleModel();
			DataBuffer destinationBuffer = ((RectangularImage)image).getRaster().getDataBuffer();

			for(int k = 0; k < data.length; k++) {

				int j_ = k / width;
				int m_ = k % height;

				double u = (k / width) / (double)width;
				double v = (k % width)/ (double)height;

				int j = (int)(width * (u * xpoints[2] + v * xpoints[0] + (1 - u - v) * xpoints[1]));
				int m = (int)(height * (u * ypoints[2] + v * ypoints[0] + (1 - u - v) * ypoints[1]));

				if( u + v < 1.0 ) {

					int wj = (j_ / BLOCK_SIZE) * BLOCK_SIZE;
					int wm = (m_ / BLOCK_SIZE) * BLOCK_SIZE;

					//destinationModel.setSample(j, m, 0,  28 * f,  destinationBuffer);
					//destinationModel.setSample(j, m, 1,  96 * f,  destinationBuffer);
					//destinationModel.setSample(j, m, 2,  255 * f,  destinationBuffer);

					destinationModel.setSample(j, m, 0,  28 * Math.min(data[width * wj + wm] / lambda, 1.0),  destinationBuffer);
					destinationModel.setSample(j, m, 1,  96 * Math.min(data[width * wj + wm] / lambda, 1.0),  destinationBuffer);
					destinationModel.setSample(j, m, 2,  255 * Math.min(data[width * wj + wm] / lambda, 1.0),  destinationBuffer);

				}

			} 

			identifySupport(image, xpoints, ypoints);

		}

		public void identifySupport(RenderedImage sourceImage, double[] xpoints, double[] ypoints) {

			int width = sourceImage.getWidth();
			int height = sourceImage.getHeight();

 			Graphics2D g2 = ((RectangularImage)sourceImage).createGraphics();
 			g2.setColor(Color.green);
 		
 			for(int k = 0; k < xpoints.length; k++) {

 				Line2D.Double nextLine = new Line2D.Double(width * xpoints[k], height * ypoints[k], width * xpoints[(k + 1) % 3], height * ypoints[(k + 1) % 3]);
 				g2.draw(nextLine); 

 			}

		}		

	}

}