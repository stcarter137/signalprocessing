package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBuffer;

public class Projection2DBuilder extends Image2DBuilder {

	protected ProjectorI projector;

	public Projection2DBuilder(ProjectorI projector) { this.projector = projector; }

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		java.awt.image.ColorModel sourceColorModel = sourceImage.getColorModel();
		java.awt.image.Raster sourceRaster = sourceImage.getData();

		int numBands = sourceRaster.getNumBands();

		int[] offsets = new int[sourceColorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, offsets);//new int[] {0, 1, 2});			

		DataBufferByte destinationBuffer = new DataBufferByte(numBands * width * height, 1);
		WritableRaster destinationRaster = Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0));

		int size = width * height;

		for(int m = 0; m < size; m++) {

			int j = m % width;
			int k = m / width;
	
			try { projector.project(j, k, sourceRaster, destinationRaster, preferences); }
			catch(RuntimeException e) {}

		}

		return new RectangularImage(sourceColorModel, destinationRaster, false, null);

	}

}