package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;

public class ImageZoomBuilder extends Image2DBuilder {

	protected double magnificationFactorX = 1.0;

	protected double magnificationFactorY = 1.0;

	public ImageZoomBuilder() { super(); }

	public ImageZoomBuilder(double magnificationFactorX, double magnificationFactorY) {

		this.magnificationFactorX = magnificationFactorX;
		this.magnificationFactorY = magnificationFactorY;

	}

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {	

		Raster sourceRaster = sourceImage.getData();
		ColorModel sourceColorModel = sourceImage.getColorModel();

		int width = sourceImage.getWidth();;
		int height = sourceImage.getHeight();

		double x = (magnificationFactorX * width - width) / 2.0;
		double y = (magnificationFactorY * height - height) / 2.0;

		int numComponents = sourceColorModel.getNumComponents();

		int[] offsets = new int[numComponents];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;		

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numComponents, numComponents * width, offsets);			
		DataBufferByte destinationBuffer = new DataBufferByte(numComponents * width * height, 1);
		WritableRaster destinationRaster = Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0));

		byte[] dataBank = destinationBuffer.getData();

		PixelInterpolationStrategy interpolationStrategy = PixelInterpolationStrategy.getInstance(preferences.getInterpolationType());

		int size = (int)(width * height);

		for(int m = 0; m < size; m++) {

			double[] pixel = new double[numComponents];	

			int j = m % width;
			int k = m / width;

			interpolationStrategy.interpolatePixel(pixel,  (x +j) / magnificationFactorX , (y + k) / magnificationFactorY, sourceRaster, preferences.getInterpolatingPolynomialDegree());

			for(int i = 0; i < numComponents; i++)
				dataBank[numComponents * width * k + numComponents * j + i] = (byte)pixel[i];

		}

		return new RectangularImage(sourceColorModel, destinationRaster, sourceColorModel.hasAlpha(), null);

	}

}









