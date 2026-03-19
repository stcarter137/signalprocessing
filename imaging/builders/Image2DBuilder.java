package signalprocessing.imaging.builders;

import signalprocessing.imaging.io.IIOImageAgent;
import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.Raster;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;
import java.awt.image.DataBufferDouble;
import java.awt.image.DataBuffer;
import java.awt.geom.Rectangle2D;
import javax.imageio.metadata.IIOMetadata;

abstract public class Image2DBuilder {

	protected Image2DBuilder() {}

	abstract public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences);

	public void writeToFile(RenderedImage sourceImage, String directory, String filename, String format) {

		try { 

			IIOImageAgent agent = new IIOImageAgent();

			//IIOMetadata metadata = agent.createMetadata(sourceImage, format);

			agent.writeRenderedImageToFile(sourceImage, directory, filename, format);

		} catch(java.io.IOException e) { System.out.println(e);}

	}

	public void bandSamples(Raster sourceRaster, double[] samples, int index) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

		int dataType = sourceRaster.getSampleModel().getDataType();
		int numBands = sourceRaster.getNumBands();

		if(dataType == DataBuffer.TYPE_DOUBLE) {

			DataBufferDouble buffer = (DataBufferDouble)sourceRaster.getDataBuffer();
			double[] dataBank = buffer.getData();

			for(int k = 0; k < height; k++)
				for(int j = 0; j < width; j++)
					samples[width * k + j] = dataBank[numBands * width * k + numBands * j + index];
		}

		else {

			sourceRaster.getSamples(0, 0, width, height, index, samples);

		}

	}

	public void setBandSamples(WritableRaster destinationRaster, int index, double[] samples) {

		int width = destinationRaster.getWidth();
		int height = destinationRaster.getHeight();

		int dataType = destinationRaster.getSampleModel().getDataType();

		int numBands = destinationRaster.getNumBands();

		if(dataType == DataBuffer.TYPE_DOUBLE) {

			DataBufferDouble db = (DataBufferDouble)destinationRaster.getDataBuffer();
			double[] dataBank = db.getData();

			for(int k = 0; k < height; k++) 
				for(int j = 0; j < width; j++)  
					dataBank[numBands * width * k + numBands * j + index] = samples[width * k + j];

		}

		else {

			destinationRaster.setSamples(0, 0, width, height, index, samples);
		
		}

	}

	public Object[] getDataBanks(RenderedImage sourceImage, int width, int height) {

		Raster sourceRaster = sourceImage.getData();

		int numBands = sourceRaster.getNumBands();

		Object[] sourceDataBanks = new Object[numBands];

		for(int j = 0; j < numBands; j++) {

			sourceDataBanks[j] = new double[width * height];
			
			bandSamples(sourceRaster, (double[])(sourceDataBanks[j]), j);
		
		}

		return sourceDataBanks;

	}

	protected RenderedImage addZeroPadding(RenderedImage sourceImage) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		int width_ = getPaddedDimension(width, 2);
		int height_ = getPaddedDimension(height, 2);

		RenderedImage destinationImage = null;

		int offsetX = (width_ - width)  / 2;
		int offsetY = (height_ - height) / 2;

		if(width_ != width || height_ != height)
			destinationImage = RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), new Rectangle2D.Double(0, 0, width_, height_));

		else
			destinationImage = sourceImage;

		return destinationImage;

	}

	protected int getPaddedDimension(int dim, int base) {

		int[] lookup = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8092};

		for(int j = 0; j < lookup.length; j++) {

			if(dim == lookup[j])
				return lookup[j];

			else if(dim > lookup[j] && dim < lookup[j + 1])
				return lookup[j + 1];
		}

		return dim;

	}

	public RenderedImage difference(RenderedImage subtendImage, RenderedImage minuendImage, double multiplier) {

		int width = subtendImage.getWidth();
		int height = subtendImage.getHeight();

		ColorModel subtendColorModel = subtendImage.getColorModel();
		Raster subtendRaster = subtendImage.getData();

		DataBuffer subtendDataBuffer = subtendRaster.getDataBuffer();
		SampleModel subtendSampleModel = subtendRaster.getSampleModel();

		int numBands = subtendSampleModel.getNumBands();
		int[] offsets = new int[subtendColorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		int size = numBands * width * height;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_DOUBLE, width, height, numBands, numBands * width, offsets);
		DataBufferDouble destinationDataBuffer = new DataBufferDouble(size, 1);

		double[] destinationBank = destinationDataBuffer.getData(0);
		
		Raster minuendRaster = minuendImage.getData();

		DataBuffer minuendDataBuffer = minuendRaster.getDataBuffer();
		SampleModel minuendSampleModel = minuendRaster.getSampleModel();

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);

		int[] bits = new int[offsets.length];

		for(int k = 0; k < bits.length; k++)
			bits[k] = 8; 
		
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, bits, subtendColorModel.hasAlpha(), false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_DOUBLE);

		for(int k = 0; k < size; k++) {

			int j = (k / numBands) % width;
			int m = (k / numBands) / width;

			double difference = minuendSampleModel.getSample(j, m, k % numBands, minuendDataBuffer) - subtendSampleModel.getSample(j, m, k % numBands, subtendDataBuffer);

			destinationBank[k] = multiplier * Math.max(difference, 0) / 255.0;

		}

		return new RectangularImage(destinationColorModel, Raster.createWritableRaster(destinationSampleModel, destinationDataBuffer, new java.awt.Point(0, 0)), subtendColorModel.hasAlpha(), null);

	}

}



