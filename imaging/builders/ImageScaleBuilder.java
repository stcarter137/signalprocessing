package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.image.AffineTransformOp;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;

public class ImageScaleBuilder extends Image2DBuilder {

	protected double scaleFactorX;
	protected double scaleFactorY;

	public ImageScaleBuilder(double[] scaleFactors) {

		this.scaleFactorX = scaleFactors[0];
		this.scaleFactorY = scaleFactors[1];

	}

	public ImageScaleBuilder(double scaleFactorX, double scaleFactorY) {

		this.scaleFactorX = scaleFactorX;
		this.scaleFactorY = scaleFactorY;

	}

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences filteringPreferences) {		

		AffineTransformOp operator = new AffineTransformOp(AffineTransform.getScaleInstance(scaleFactorX, scaleFactorY),new RenderingHints(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC));

		Raster sourceRaster = sourceImage.getData();
		ColorModel sourceColorModel = sourceImage.getColorModel();

		Raster scaledRaster = operator.filter(sourceRaster, null);
		return RectangularImage.createInstance(sourceColorModel, scaledRaster, scaledRaster.getWidth(), scaledRaster.getHeight());

	}

}