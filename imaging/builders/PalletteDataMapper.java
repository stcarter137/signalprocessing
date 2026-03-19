package signalprocessing.imaging.builders;

import signalprocessing.computationalstatistics.SamplingManager;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.IndexColorModel;
import java.awt.image.RenderedImage;
import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.awt.Color;

public class PalletteDataMapper implements DataMapperI  {

	public static final int[][] BLUE_THEME =  {{0, 0, 255}, {255, 0, 0}, {0, 0, 0}};

	public static final int[][] PACIFIC_THEME = {{22, 211, 255}, {0, 137, 0}, {0, 0, 0}};

	public static final int[][] HEAT_THEME = {{0, 0, 255}, {0, 0, 188}, {0, 0, 177}};

	public static final int[][] EMERALD_THEME = {{88, 127, 16}, {8, 145, 255}, {12, 16, 255}};

	public static final int[][] SOLAR_THEME = {{9, 0, 2}, {0, 227, 82}, {18, 255, 255}};

	public static int PALLETTE_SIZE = 256;

	public static int BLOCK_SIZE = 6;

	public static int DATA_MODEL_SCALING = 0x0000C0;

	public static int FIXED_SCALING = 0x0000D0;	

	protected CoordinateSystemI coordinateSystem;

	protected byte[] palletteR = new byte[PalletteDataMapper.PALLETTE_SIZE];
	
	protected byte[] palletteG = new byte[PalletteDataMapper.PALLETTE_SIZE];
	
	protected byte[] palletteB = new byte[PalletteDataMapper.PALLETTE_SIZE];

	protected int[] extremaB = PACIFIC_THEME[0];

	protected int[] extremaG = PACIFIC_THEME[1];

	protected int[] extremaR = PACIFIC_THEME[2];

	protected double fixedPalletteMapScalingMin = 0.0;

	protected double fixedPalletteMapScalingMax = 64.0;

	protected int palleteMapScalingMode = DATA_MODEL_SCALING;

	public PalletteDataMapper(int coordinateSystemKey) {

		if(coordinateSystemKey == DataMapperI.CARTESIAN_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new CartesianCoordinateSystem();

		else if(coordinateSystemKey == DataMapperI.BARYCENTRIC_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new BarycentricCoordinateSystem();


		buildPallette(palletteR, extremaR[0], extremaR[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteR, extremaR[1], extremaR[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

		buildPallette(palletteG, extremaG[0], extremaG[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteG, extremaG[1], extremaG[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

		buildPallette(palletteB, extremaB[0], extremaB[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteB, extremaB[1], extremaB[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

	}

	public PalletteDataMapper(int coordinateSystemKey, int[][] palletteTheme) {

		if(coordinateSystemKey == CARTESIAN_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new CartesianCoordinateSystem();

		else if(coordinateSystemKey == BARYCENTRIC_COORDINATE_SYSTEM_KEY)
			coordinateSystem = new BarycentricCoordinateSystem();

		extremaB = palletteTheme[0];
		extremaG = palletteTheme[1];
		extremaR = palletteTheme[2];

		buildPallette(palletteR, extremaR[0], extremaR[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteR, extremaR[1], extremaR[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

		buildPallette(palletteG, extremaG[0], extremaG[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteG, extremaG[1], extremaG[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

		buildPallette(palletteB, extremaB[0], extremaB[1], 0, PalletteDataMapper.PALLETTE_SIZE / 2 - 1);
		buildPallette(palletteB, extremaB[1], extremaB[2], PalletteDataMapper.PALLETTE_SIZE / 2, PalletteDataMapper.PALLETTE_SIZE - 1);

	}

	public RenderedImage mapDataToImage(double[] data, int width, int height) {

		normalizeDataModel(data);

		double[] extrema = new double[2];
		setPalletteMapExtrema(data, extrema);

		int[] offsets = new int[3];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;	

		WritableRaster raster = Raster.createWritableRaster(new SinglePixelPackedSampleModel(DataBuffer.TYPE_BYTE, width, height, new int[] {0xff}), 
															new DataBufferByte(width * height, 1), 
															new java.awt.Point(0, 0));

		RectangularImage image =  new RectangularImage(new IndexColorModel(8, 256, palletteR, palletteG, palletteB), raster, false, null);

		this.coordinateSystem.set(image, data, extrema);

		return image;

	}

	protected void setPalletteMapExtrema(double[] data, double[] extrema) {

		if(palleteMapScalingMode == DATA_MODEL_SCALING) {

			extrema[0] = 0;
			extrema[1] = 1;


		}

		else if (palleteMapScalingMode == FIXED_SCALING) {

			extrema[0] = fixedPalletteMapScalingMin;
			extrema[1] = fixedPalletteMapScalingMax;

		}

	}

	protected void buildPallette(byte[] pallette, int lowColor, int highColor, int lowIndex, int highIndex) {


		int gradient = highColor - lowColor;
		int length = highIndex - lowIndex + 1;

		for(int k = 0; k < length; k++) 
			pallette[lowIndex + k] = (byte)(lowColor + k * ((double)(highColor - lowColor)) / (length - 1));				

	}

	protected int getPalletteIndex(double pVal, double pLow, double pHigh) {

		double gradient = pHigh - pLow;

		int index = (int)(PalletteDataMapper.PALLETTE_SIZE * (pVal - pLow) / gradient); 

		return (index > 255) ? 255 : index;

	}

	protected void normalizeDataModel(double[] dataModel) {

		double max = SamplingManager.maximum(dataModel);
		double min = SamplingManager.minimum(dataModel);

		double range = max - min;

		for(int k = 0; k < dataModel.length; k++)
			dataModel[k] = (dataModel[k] - min) / range;

	}

	public CoordinateSystemI getCoordinateSystem() { return coordinateSystem; }

	public byte[] getPalletteR() { return this.palletteR; }

	public byte[] getPalletteG() { return this.palletteG; }

	public byte[] getPalletteB() { return this.palletteB; }

	public int[] getExtremaR() { return this.extremaR; }

	public int[] getExtremaG() { return this.extremaG; }

	public int[] getExtremaB() { return this.extremaB; }

	public double getFixedPalletteMapScalingMin() { return this.fixedPalletteMapScalingMin; }

	public double getFixedPalletteMapScalingMax() { return this.fixedPalletteMapScalingMax; }

	public void setCoordinateSystem(CoordinateSystemI coordinateSystem) { this.coordinateSystem = coordinateSystem; }

	public void setPalletteR(byte[] palletteR) { this.palletteR = palletteR; }

	public void setPalletteG(byte[] palletteG) { this.palletteG = palletteG; }

	public void setPalletteB(byte[] palletteB) { this.palletteB = palletteB; }	

	public void setExtremaR(int[] extremaR) { this.extremaR = extremaR; }

	public void setExtremaG(int[] extremaG) { this.extremaG = extremaG; }		

	public void setExtremaB(int[] extremaB) { this.extremaB = extremaB; }	

	public void setFixedPalletteMapScalingMin(double fixedPalletteMapScalingMin) { this.fixedPalletteMapScalingMin = fixedPalletteMapScalingMin; }

	public class CartesianCoordinateSystem implements CoordinateSystemI {

		public CartesianCoordinateSystem() {}

		public void set(RenderedImage image, double[] data, double[] extrema) {

			int width = image.getWidth();
			int height = image.getHeight();	

			SampleModel destinationModel = ((RectangularImage)image).getSampleModel();
			DataBuffer destinationBuffer = ((RectangularImage)image).getRaster().getDataBuffer();

			for(int k = 0; k < height; k++) {
				for(int j = 0; j < width; j++) { 

					int wj = (j / BLOCK_SIZE) * BLOCK_SIZE;
					int wk = (k / BLOCK_SIZE) * BLOCK_SIZE;

					destinationModel.setSample(j, k, 0, getPalletteIndex(data[width * wj + wk], extrema[0], extrema[1]),  destinationBuffer);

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

					destinationModel.setSample(j, m, 0, getPalletteIndex(data[width * wj + wm], extrema[0], extrema[1]),  destinationBuffer);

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