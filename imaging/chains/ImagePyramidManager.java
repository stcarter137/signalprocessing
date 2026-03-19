package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.DataOperationBuilder;
import signalprocessing.imaging.builders.RectangularImage;
import signalprocessing.imaging.builders.FilteringPreferences;
import signalprocessing.imaging.dataoperators.ConvolutionOperator;
import signalprocessing.imaging.dataoperators.GaussianKernelEvaluator;
import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferDouble;

public class ImagePyramidManager {

	protected InverseDirectedGraph baseRenderGraph;

	public ImagePyramidManager() {}

	public ImagePyramidManager(InverseDirectedGraph baseRenderGraph) { this.baseRenderGraph = baseRenderGraph; }

	public void resolutionDecomposition(Object[] decompositions) { 

		recursiveResolutionDecomposition(decompositions, baseRenderGraph.pull(), 0); 

	}

	protected void recursiveResolutionDecomposition(Object[] decompositions, RenderedImage currentResolution, int nextLevel) {

		if(nextLevel == 0) {

			decompositions[nextLevel] = new RenderedImage[]{currentResolution, null};

			recursiveResolutionDecomposition(decompositions, currentResolution, nextLevel + 1 );	

		}

		else if(nextLevel <  decompositions.length) {

			decompositions[nextLevel] = ImagePyramidManager.pyramidUp(currentResolution);

			recursiveResolutionDecomposition(decompositions, ((RenderedImage[])decompositions[nextLevel])[0], nextLevel + 1 );

		}

	}

	public static RenderedImage[] pyramidUp(RenderedImage sourceImage) {

		DataOperationBuilder convolutionBuilder = new DataOperationBuilder(new ConvolutionOperator(new GaussianKernelEvaluator(1.0)));

		RenderedImage blurredImage = convolutionBuilder.build(sourceImage, new FilteringPreferences());

		RenderedImage laplacianImage = convolutionBuilder.difference(sourceImage, blurredImage, 2);

		return new RenderedImage[] {ImagePyramidManager.downsample(blurredImage), laplacianImage};

	}

	public static RenderedImage pyramidDown(RenderedImage[] resolutionImages) { return ImagePyramidManager.upsample(resolutionImages[0], resolutionImages[1]); }

	public static RenderedImage downsample(RenderedImage sourceImage) {

		int width = sourceImage.getWidth() / 2;
		int height = sourceImage.getHeight() / 2;

		ColorModel sourceColorModel = sourceImage.getColorModel();
		Raster sourceRaster = sourceImage.getData();

		DataBuffer sourceDataBuffer = sourceRaster.getDataBuffer();
		SampleModel sourceSampleModel = sourceRaster.getSampleModel();

		int numBands = sourceSampleModel.getNumBands();
		int[] offsets = new int[sourceColorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		int size = numBands * width * height;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, width, height, numBands, numBands * width, offsets);
		DataBufferByte destinationDataBuffer = new DataBufferByte(size, 1);

		byte[] destinationBank = destinationDataBuffer.getData(0);

		for(int k = 0; k < size; k++) {

			int j = (k / numBands) % width;
			int m = (k / numBands) / width;

			destinationBank[k] = (byte)sourceSampleModel.getSample(2 * j, 2 * m, k % numBands, sourceDataBuffer);
		
		}

		ColorSpace destinationColorSpace = ColorSpace.getInstance(java.awt.color.ColorSpace.CS_sRGB);

		int[] bits = new int[offsets.length];

		for(int k = 0; k < bits.length; k++)
			bits[k] = 8; 

		ColorModel destinationColorModel = new ComponentColorModel(destinationColorSpace, bits, sourceColorModel.hasAlpha(), false, java.awt.Transparency.OPAQUE, DataBuffer.TYPE_BYTE);

		return new RectangularImage(destinationColorModel, Raster.createWritableRaster(destinationSampleModel, destinationDataBuffer, new java.awt.Point(0, 0)), sourceColorModel.hasAlpha(), null);

	}	

	public static RenderedImage upsample(RenderedImage sourceImage, RenderedImage laplacian) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		ColorModel sourceColorModel = sourceImage.getColorModel();
		Raster sourceRaster = sourceImage.getData();

		DataBuffer sourceDataBuffer = sourceRaster.getDataBuffer();
		SampleModel sourceSampleModel = sourceRaster.getSampleModel();

		int numBands = sourceSampleModel.getNumBands();
		int[] offsets = new int[sourceColorModel.getNumComponents()];

		for(int k = 0; k < offsets.length; k++)
			offsets[k] = k;

		Raster laplacianRaster = laplacian.getData();

		DataBuffer laplacianDataBuffer = laplacianRaster.getDataBuffer();
		SampleModel laplacianSampleModel = laplacianRaster.getSampleModel();

		int size = numBands * width * height;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_BYTE, 2 * width, 2 * height, numBands, 2 * numBands * width, offsets);
		DataBufferByte destinationDataBuffer = new DataBufferByte(4 * size, 1);

		byte[] destinationBank = destinationDataBuffer.getData(0);

		for(int k = 0; k < size; k++) {

			int j = (k / numBands) % width;
			int m = (k / numBands) / width;

			destinationBank[numBands * (2 * width) * (2 * m) + numBands * (2 * j) + (k % numBands)] = (byte)sourceSampleModel.getSample(j, m, k % numBands, sourceDataBuffer);
			destinationBank[numBands * (2 * width) * (2 * m + 1) + numBands * (2 * j + 1) + (k % numBands)] = (byte)(destinationBank[numBands * (2 * width) * (2 * m) + numBands * (2 * j) + (k % numBands)] + laplacianSampleModel.getSample(j, m, k % numBands, laplacianDataBuffer) - 128);


		}

		return new RectangularImage(sourceColorModel, Raster.createWritableRaster(destinationSampleModel, destinationDataBuffer, new java.awt.Point(0, 0)), sourceColorModel.hasAlpha(), null);

	}	

}