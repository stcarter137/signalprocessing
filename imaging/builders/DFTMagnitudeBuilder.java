package signalprocessing.imaging.builders;

import signalprocessing.imaging.dataoperators.ComplexNumberMappingI;
import signalprocessing.imaging.dataoperators.ComplexRasterTransformerI;
import signalprocessing.imaging.dataoperators.Frequency2DTransformer;
import java.awt.image.RenderedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferDouble;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;

public class DFTMagnitudeBuilder extends Image2DBuilder {

	protected ComplexNumberMappingI complexMapping;

	public DFTMagnitudeBuilder() { 

		super(); 

		this.complexMapping = new ComplexNumberMappingI.MagnitudeMap();

	}

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

		RenderedImage paddedImage = addZeroPadding(sourceImage);
		ColorModel sourceColorModel = sourceImage.getColorModel();

		int width = paddedImage.getWidth();
		int height= paddedImage.getHeight();	

		Raster sourceRaster = paddedImage.getData();
		int numBands = sourceRaster.getNumBands();

		Object[] dataBanks = getDataBanks(paddedImage, width, height);
		calculateDFTMagnitude(dataBanks, width, height, sourceColorModel.getNumColorComponents());

		int[] bandIndices = new int[numBands];

		for(int j = 0; j < bandIndices.length; j++)
			bandIndices[j] = j;

		SampleModel destinationSampleModel =  new PixelInterleavedSampleModel(DataBuffer.TYPE_DOUBLE, width, height, numBands, numBands * width, bandIndices);
		DataBuffer destinationBuffer = new DataBufferDouble(numBands * width * height , 1);	
		WritableRaster destinationRaster =  Raster.createWritableRaster(destinationSampleModel, destinationBuffer, new Point(0,0));

		for(int j = 0; j < numBands; j++) 
			setBandSamples(destinationRaster, j, (double[])dataBanks[j]);

		return RectangularImage.createInstance(sourceColorModel, destinationRaster, new Rectangle2D.Double(0, 0, paddedImage.getWidth(), paddedImage.getHeight()));

	}

	protected void calculateDFTMagnitude(Object[] dataBanks, int width, int height, int numComponents) {

		Object[] sourceDataBanks = new Object[numComponents];

		for(int k = 0; k < numComponents; k++)
			sourceDataBanks[k] = dataBanks[k];

		ComplexRasterTransformerI forwardTransformer = new Frequency2DTransformer.FFTForwardTransformer();
		Object[] transformedBanks = forwardTransformer.transform(sourceDataBanks, width / 2, height / 2, width, height, ComplexRasterTransformerI. REAL_TO_COMPLEX);	

		for(int j = 0; j < numComponents; j++) {
		
			double[] r_k = (double[])dataBanks[j];

			double[] zRe_k = (double[])(transformedBanks[2 * j]);
			double[] zIm_k = (double[])(transformedBanks[2 * j + 1]);

			for(int k = 0; k  < r_k.length; k++) 
				r_k[k] = Math.min(500.0 * complexMapping.map(zRe_k[k], zIm_k[k]), 255.0);

		}

	}

}