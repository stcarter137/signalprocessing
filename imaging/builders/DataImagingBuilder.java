package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;

abstract public class DataImagingBuilder extends Image2DBuilder {

	protected DataMapperI dataMapper;

	protected DataImagingBuilder(DataMapperI dataMapper) { this.dataMapper = dataMapper; }

	abstract public void buildDataModel(double[] data, RenderedImage sourceImage, FilteringPreferences preferences);

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		double[] data = new double[width * height];		
		buildDataModel(data, sourceImage, preferences);

		System.out.println("three");
		RenderedImage image = dataMapper.mapDataToImage(data, width, height);
		System.out.println("four");
		return image;

	}

}

	
