package signalprocessing.imaging.builders;

import signalprocessing.imaging.dataoperators.DataOperator;
import signalprocessing.computationalstatistics.SamplingManager;
import java.awt.image.RenderedImage;
import java.awt.geom.Rectangle2D;

public class DataOperationBuilder extends Image2DBuilder {

	protected DataOperator operator;

	public DataOperationBuilder(DataOperator operator) { 

		super(); 

		this.operator = operator;

	}

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences filteringPreferences) {

		RenderedImage paddedImage = addZeroPadding(sourceImage);

		int width = paddedImage.getWidth();
		int height = paddedImage.getHeight();

		int[] indices = filteringPreferences.getBandFilteringIndices();

		Object[] sourceDataBanks = getDataBanks(paddedImage, width, height);

		Object[] modifiedDataBanks =  operator.operate(sourceDataBanks, indices, width, height);

		for(int j = 0; j < modifiedDataBanks.length; j++)
			sourceDataBanks[j] = modifiedDataBanks[j];

		return RectangularImage.createInstance(sourceDataBanks, sourceImage.getColorModel(), width, height, new Rectangle2D.Double(0, 0, sourceImage.getWidth(), sourceImage.getHeight()));

	}

} 