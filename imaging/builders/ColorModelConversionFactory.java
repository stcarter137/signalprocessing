package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;
import java.awt.image.ColorConvertOp;
import java.awt.image.Raster;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_Profile;
import java.awt.color.ICC_ColorSpace;
import java.awt.image.IndexColorModel;
import java.awt.image.ColorModel;

public class ColorModelConversionFactory {

	protected ColorModelConversionFactory() {}

	public static final int LUMINANCE_MASK = 0x0000FF;

	public static final int CHROMINANCE_MASK = 0xFFFF00;

	public static final int BCHROMINANCE_MASK = 0x00FF00;

	public static final int RCHROMINANCE_MASK = 0xFF0000;

	public static RenderedImage extractLuminanceComponent(RenderedImage sourceImage, int band) {

		ColorConvertOp op = new ColorConvertOp(ColorSpace.getInstance(java.awt.color.ColorSpace.CS_PYCC), null);

		RenderedImage filteredImage = op.filter(RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()), null);

		return RectangularImage.createGrayScaleInstance(filteredImage.getData(), band);

	}

	public static RenderedImage extractChrominanceComponent(RenderedImage sourceImage, int bitmask) {

		ColorConvertOp op = new ColorConvertOp(ColorSpace.getInstance(java.awt.color.ColorSpace.CS_PYCC), null);

		RenderedImage filteredImage = op.filter(RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()), null);

		return RectangularImage.buildMaskedInstance(filteredImage.getColorModel(), filteredImage.getData(), bitmask);

	}

	public static class RGBConverter extends Image2DBuilder {

		public RGBConverter() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) { 

			ColorSpace colorSpace = ColorSpace.getInstance(ColorSpace.CS_sRGB);

			ColorConvertOp op = new ColorConvertOp(colorSpace, null);

			return op.filter(RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()), null);


		/*	ColorModel colorModel = sourceImage.getColorModel();
			Raster raster = sourceImage.getData();

			RenderedImage destinationImage = null;

			try { destinationImage = RectangularImage.createRGBInstance((IndexColorModel)colorModel, raster.getSampleModel(), raster.getDataBuffer()); }  
			catch(Exception e) {System.out.println(e);}

			return destinationImage;
*/
		}

	}

	public static class CMYKConverter extends Image2DBuilder {

		public CMYKConverter() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

			ColorConvertOp op = null;

			try {

				ICC_Profile profile = ICC_Profile.getInstance("CGATS21_CRPC1.icc");
				ICC_ColorSpace space = new ICC_ColorSpace(profile);

				op = new ColorConvertOp(space, null);


			} catch(java.io.IOException e) {}

			return op.filter(RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()), null);

		}


	}

	public static class ICCProfileConverter extends Image2DBuilder {

		protected String profilePath;

		public ICCProfileConverter(String profilePath) { this.profilePath = profilePath; }

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

			ColorConvertOp op = null;

			try {

				ICC_Profile profile = ICC_Profile.getInstance(profilePath);
				ICC_ColorSpace space = new ICC_ColorSpace(profile);

				op = new ColorConvertOp(space, null);


			} catch(java.io.IOException e) {}

			return op.filter(RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()), null);

		}


	}	

	public static class LuminanceBuilder extends Image2DBuilder {

		public LuminanceBuilder() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) { 

			return extractLuminanceComponent(sourceImage, 0); 

		}

	}	


	public static class ChrominanceBuilder extends Image2DBuilder {

		public ChrominanceBuilder() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

		 	return extractChrominanceComponent(sourceImage, CHROMINANCE_MASK); 

		}	

	}


	public static class BChrominanceBuilder extends Image2DBuilder {

		public BChrominanceBuilder() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

			int renderingHint = preferences.getYCC_RenderingHint();

			if(renderingHint == FilteringPreferences.CHROMINANCE_AS_GRAY_SCALE)
				return extractLuminanceComponent(sourceImage, 1);

			else if(renderingHint == FilteringPreferences.CHROMINANCE_BIT_MASKED)
				return extractChrominanceComponent(sourceImage, BCHROMINANCE_MASK);

			throw new MissingRenderingHintException();

		}

	}

	public static class RChrominanceBuilder extends Image2DBuilder {

		public RChrominanceBuilder() {}

		public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

			int renderingHint = preferences.getYCC_RenderingHint();

			if(renderingHint == FilteringPreferences.CHROMINANCE_AS_GRAY_SCALE) 
				return extractLuminanceComponent(sourceImage, 2);

			else if(renderingHint == FilteringPreferences.CHROMINANCE_BIT_MASKED)
				return extractChrominanceComponent(sourceImage, RCHROMINANCE_MASK);

			throw new MissingRenderingHintException();

		}

	}


}