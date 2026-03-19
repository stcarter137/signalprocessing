package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;

public class ImageInversionBuilder extends Image2DBuilder {

	public ImageInversionBuilder() { super(); }

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {	

		Raster sourceRaster = sourceImage.getData();
		ColorModel sourceColorModel = sourceImage.getColorModel();

		int width = sourceImage.getWidth();;
		int height = sourceImage.getHeight();

		int numComponents = sourceColorModel.getNumComponents();

		int[] offsets = new int[numComponents];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;		

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numComponents, numComponents * width, offsets);			
		DataBufferByte destinationBuffer = new DataBufferByte(numComponents * width * height, 1);
		WritableRaster destinationRaster = Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0));

		byte[] dataBank = destinationBuffer.getData();

		int size = (int)(width * height);

		for(int m = 0; m < size; m++) {

			double[] pixel = new double[numComponents];	

			int j = m % width;
			int k = m / width;

			sourceRaster.getPixel(j, k, pixel);

			for(int i = 0; i < numComponents; i++)
				dataBank[numComponents * width * k + numComponents * j + i] = (byte)(255 - pixel[i]);

		}

		return new RectangularImage(sourceColorModel, destinationRaster, sourceColorModel.hasAlpha(), null);

	}

}









