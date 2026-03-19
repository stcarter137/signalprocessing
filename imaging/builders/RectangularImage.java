package signalprocessing.imaging.builders;

import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferDouble;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferByte;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.IndexColorModel;
import java.awt.color.ColorSpace;
import java.util.Hashtable;

public class RectangularImage extends BufferedImage {

	public RectangularImage(ColorModel colorModel, WritableRaster raster, boolean isRasterPremultiplied, Hashtable properties) { super(colorModel, raster, isRasterPremultiplied, properties); }

	public RectangularImage(int width, int height, int imageType) { super(width, height, imageType); }

	public static RectangularImage createInstance(ColorModel colorModel, Raster sourceRaster, int width, int height) { return RectangularImage.createInstance(colorModel, sourceRaster, new Rectangle2D.Double(0, 0, width, height)); }

	public static RectangularImage createTriangularCoordinatesInstance(IndexColorModel indexColorModel, SampleModel sampleModel, DataBuffer dataBuffer) {

		int width = sampleModel.getWidth();
		int height = sampleModel.getHeight();

		int numBands = indexColorModel.getNumColorComponents();
		int mapSize = indexColorModel.getMapSize();

		byte[][] maps = new byte[numBands][mapSize];

		indexColorModel.getReds(maps[0]);
		indexColorModel.getGreens(maps[1]);
		indexColorModel.getBlues(maps[2]);				

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, new int[] {0, 1, 2});			
		DataBufferByte destinationBuffer = new DataBufferByte(numBands * width * height, 1);
	
		byte[] dataBank = destinationBuffer.getData();

		for(int k = 0; k < height; k++) {				
			for(int j = 0; j < width; j++) {

				int s = sampleModel.getSample(j, k, 0, dataBuffer);

				for(int i = 0; i < numBands; i++) 
					dataBank[numBands * width * k + numBands * j + i] = maps[i][s];

			}

		}

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, new int[] {8, 8, 8}, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		return new RectangularImage(destinationColorModel,
									Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), 
									false, 
									null);
		
	}

	public static RectangularImage createInstance(ColorModel colorModel, Raster sourceRaster, Rectangle2D.Double rect) {

		int numBands = sourceRaster.getNumBands();

		DataBuffer sourceBuffer = sourceRaster.getDataBuffer();
		SampleModel sourceModel = sourceRaster.getSampleModel();

		int[] offsets = new int[colorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		int width = (int)rect.getWidth();
		int height = (int)rect.getHeight();
	
		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, offsets);//new int[] {0, 1, 2});			
		DataBuffer destinationBuffer = new DataBufferByte(numBands * width * height, 1);
		WritableRaster destinationRaster = Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0));

		byte[] dataBank = ((DataBufferByte)destinationBuffer).getData();

		int width_ = Math.min(width,  sourceRaster.getWidth());
		int height_ = Math.min(height, sourceRaster.getHeight());

		int size = numBands * width * height;

		for(int i = 0; i < numBands; i++) {
			for(int k = 0; k < height_; k++) {				
				for(int j = 0; j < width_; j++) {

					try { dataBank[numBands * width * k + numBands * j + i] = (byte)sourceModel.getSampleDouble((int)rect.x + j, (int)rect.y + k, i, sourceBuffer); } 
					
					catch(Exception e) {}

				}
			}
		}

		return new RectangularImage(colorModel, destinationRaster, colorModel.hasAlpha(), null);				

	}

	public static RectangularImage createRGBInstance(IndexColorModel indexColorModel, SampleModel sampleModel, DataBuffer dataBuffer) {

		int width = sampleModel.getWidth();
		int height = sampleModel.getHeight();

		int numBands = indexColorModel.getNumColorComponents();
		int mapSize = indexColorModel.getMapSize();

		byte[][] maps = new byte[numBands][mapSize];

		indexColorModel.getReds(maps[0]);
		indexColorModel.getGreens(maps[1]);
		indexColorModel.getBlues(maps[2]);				

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, new int[] {0, 1, 2});			
		DataBufferByte destinationBuffer = new DataBufferByte(numBands * width * height, 1);
	
		byte[] dataBank = destinationBuffer.getData();

		for(int k = 0; k < height; k++) {				
			for(int j = 0; j < width; j++) {

				int s = sampleModel.getSample(j, k, 0, dataBuffer);

				for(int i = 0; i < numBands; i++) 
					dataBank[numBands * width * k + numBands * j + i] = maps[i][s];

			}

		}

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, new int[] {8, 8, 8}, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		return new RectangularImage(destinationColorModel,
									Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), 
									false, 
									null);

	}

	public static RectangularImage createRGBInstance(Raster sourceRaster) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

        SampleModel sourceSampleModel = sourceRaster.getSampleModel();
		DataBuffer sourceBuffer = sourceRaster.getDataBuffer();

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, new int[] {8, 8, 8}, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, 3, 3 *width, new int[] {0, 1, 2});//new int[] {0, 1, 2});			
		DataBuffer destinationBuffer = new DataBufferByte(3 * width * height, 1);

		byte[] dataBank = ((DataBufferByte)destinationBuffer).getData();

		int size = width * height;
		int numBands = 3;

		for(int k = 0; k < size; k++) {

			byte red = (byte)sourceSampleModel.getSample(k % width, k / width, 0, sourceBuffer);
			byte green = (byte)sourceSampleModel.getSample(k % width, k / width, 1, sourceBuffer);		
			byte blue = (byte)sourceSampleModel.getSample(k % width, k / width, 2, sourceBuffer);

			dataBank[k * numBands + 0] = red;
			dataBank[k * numBands + 1] = green;	
			dataBank[k * numBands + 2] = blue;						

		}

		return new RectangularImage(destinationColorModel, Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), destinationColorModel.hasAlpha(), null);

	}	

	public static RectangularImage createInstanceFromBuffer(DataBuffer sourceBuffer, int width, int height, int numBands) {

		int scanlineStride = numBands * width;

		int[] bandIndices = new int[numBands];

		int[] colorBits = new int[numBands];

		for(int j = 0; j < bandIndices.length; j++)
			bandIndices[j] = j;

		for(int j = 0; j < colorBits.length; j++)
			colorBits[j] = 8;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_DOUBLE, width, height, numBands, scanlineStride, bandIndices);
		WritableRaster destinationRaster =  Raster.createWritableRaster(destinationSampleModel, sourceBuffer, new Point(0,0));	

		ColorSpace colorSpace = (numBands > 1) ? ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB) : ColorSpace.getInstance(java.awt.color.ColorSpace.CS_GRAY); 
		ColorModel colorModel = new ComponentColorModel(colorSpace, colorBits, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_DOUBLE);

		return new RectangularImage(colorModel, Raster.createWritableRaster(destinationSampleModel, sourceBuffer, new java.awt.Point(0, 0)), false, null);

	}

	public static RectangularImage createGrayScaleInstance(Raster sourceRaster, int bandIndex) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

        SampleModel sourceSampleModel = sourceRaster.getSampleModel();
		DataBuffer sourceBuffer = sourceRaster.getDataBuffer();

        int numBands = sourceSampleModel.getNumBands();

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_GRAY);
		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, new int[] {8}, false, false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, 1, width, new int[] {0});//new int[] {0, 1, 2});			
		DataBuffer destinationBuffer = new DataBufferByte(numBands * width * height, 1);

		byte[] dataBank = ((DataBufferByte)destinationBuffer).getData();

		int size = width * height;

		for(int k = 0; k < size; k++)
			dataBank[k] = (byte)sourceSampleModel.getSample(k % width, k / width, bandIndex, sourceBuffer);

		return new RectangularImage(destinationColorModel, Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), destinationColorModel.hasAlpha(), null);

	}	

	public static RenderedImage buildMaskedInstance(ColorModel colorModel, Raster sourceRaster, int bitmask) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

		int numBands =  sourceRaster.getNumBands();

		SampleModel sourceSampleModel = sourceRaster.getSampleModel();
		DataBuffer sourceBuffer = sourceRaster.getDataBuffer();

		int[] offsets = new int[colorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, offsets);			
		DataBuffer destinationBuffer = new DataBufferByte(numBands * width * height, 1);

		byte[] dataBank = ((DataBufferByte)destinationBuffer).getData();

		int size = numBands * width * height;

		for(int k = 0; k < size; k++) {

			int  m = 8 * (k % numBands);

			byte pixel = (byte)sourceSampleModel.getSample((k / numBands) % width, (k / numBands) / width, k % numBands, sourceBuffer); 

			dataBank[k] = (byte)(((pixel << m) & bitmask) >> m);

		}

		return new RectangularImage(colorModel, Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), colorModel.hasAlpha(), null);

	}	

	public static RenderedImage createInstance(ColorModel colorModel, Raster parentRaster, Raster subRaster, java.awt.geom.RectangularShape regionOfInterest, double paddingX, double paddingY) { 

		int numBands = parentRaster.getNumBands();	

		int width_ = (int)parentRaster.getWidth();
		int height_ = (int)parentRaster.getHeight();

		int scanlineStride = numBands * width_;
		int size = scanlineStride * height_;

		int[] offsets = new int[colorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width_, height_, numBands, scanlineStride, offsets);
		DataBufferByte destinationBuffer = new DataBufferByte(size, 1);

		byte[] dataBank = destinationBuffer.getData();

		for(int m = 0; m < size; m++) 
			dataBank[m] = (byte)RectangularImage.getPreferredSample(parentRaster, subRaster, regionOfInterest, m % numBands, (m / numBands) % width_, (m / numBands) / width_, paddingX, paddingY);

		return new RectangularImage(colorModel, Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new java.awt.Point(0, 0)), false, null);				

	}

	public static RenderedImage createInstance(Object[] dataBanks, ColorModel colorModel, int width, int height, Rectangle2D rect) {

		int numBands = dataBanks.length;

		int[] bandIndices = new int[numBands];

		for(int j = 0; j < bandIndices.length; j++)
			bandIndices[j] = j;

		int width_ = (int)rect.getWidth();
		int height_ = (int)rect.getHeight();

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width_, height_, numBands, numBands * width_, bandIndices);
		DataBufferByte destinationBuffer = new DataBufferByte(numBands * width_ * height_ , 1);	

		byte[] destinationBank = destinationBuffer.getData();

		int size = numBands * width_ * height_;

		for(int k = 0; k < size; k++) {

			double x = ((double[])dataBanks[k % numBands])[width * ((k / numBands) / width_) + ((k / numBands) % width_)];

			destinationBank[k] = (byte)(Math.min(Math.max(x, 0), 255 ));

		}

		WritableRaster destinationRaster =  Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new Point(0,0));

		return new RectangularImage(colorModel, destinationRaster, colorModel.hasAlpha(), null);

	}

	public static int getPreferredSample(Raster parentRaster, Raster subRaster, java.awt.geom.RectangularShape regionOfInterest, int bandIndex, int x, int y, double paddingX, double paddingY) {

		SampleModel subModel = subRaster.getSampleModel();
		DataBuffer subBuffer = subRaster.getDataBuffer();

		SampleModel parentModel = parentRaster.getSampleModel();
		DataBuffer parentBuffer = parentRaster.getDataBuffer();

		if(regionOfInterest.contains(x, y))
			return subModel.getSample(x + (int)(paddingX - regionOfInterest.getX()), y + (int)(paddingY - regionOfInterest.getY()), bandIndex, subBuffer)	;

		else	
			return parentModel.getSample(x, y, bandIndex, parentBuffer);

	}

}