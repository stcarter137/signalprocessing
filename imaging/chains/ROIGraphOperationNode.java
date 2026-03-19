package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.Image2DBuilder;
import signalprocessing.imaging.builders.FilteringPreferences;
import signalprocessing.imaging.builders.RectangularImage;
import java.awt.image.RenderedImage;
import java.awt.geom.RectangularShape;
import java.awt.geom.Rectangle2D;

public class ROIGraphOperationNode extends RenderGraphOperationNode {

	public static final int EXTERIOR_OPERATION = 0xAAAFFF;
	public static final int INTERIOR_OPERATION = 0xBBBEEE;

	protected RectangularShape regionOfInterest;

	public ROIGraphOperationNode (Image2DBuilder imageBuilder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences, RenderGraphNode parentNode, RenderGraphNode childNode) {

		super(imageBuilder, filteringPreferences, parentNode, childNode);

		this.regionOfInterest = regionOfInterest;

	}

	public ROIGraphOperationNode(Image2DBuilder builder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences, RenderGraphNode parentNode) { this(builder, regionOfInterest, filteringPreferences, parentNode, null); } 

	public ROIGraphOperationNode(Image2DBuilder builder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences) { this(builder, regionOfInterest, filteringPreferences, null, null); } 

	public static RenderGraphOperationNode createInstance(Image2DBuilder builder, RectangularShape regionOfInterest, int topologyKey, FilteringPreferences filteringPreferences) {

		if(topologyKey == ROIGraphOperationNode.INTERIOR_OPERATION)
			return new ROIGraphOperationNode(builder, regionOfInterest, filteringPreferences);

		else if(topologyKey == ROIGraphOperationNode.EXTERIOR_OPERATION)
			return new ExteriorGraphOperationNode(builder, regionOfInterest, filteringPreferences);

		throw new RuntimeException();

	}

	public RenderedImage render() {

		RenderedImage exteriorImage = parentNode.render();

		int width = exteriorImage.getWidth();
		int height = exteriorImage.getHeight();

		if(regionOfInterest != null) {

			double paddingX = filteringPreferences.getROIPaddingX();
			double paddingY = filteringPreferences.getROIPaddingY();

			Rectangle2D.Double bounds = new Rectangle2D.Double( regionOfInterest.getX() - paddingX, 
										  	 				  	regionOfInterest.getY() - paddingY, 
										   	 					regionOfInterest.getWidth() + (2 * paddingX),
										   	 					regionOfInterest.getHeight() + (2 * paddingY));

			RenderedImage interiorImage = RectangularImage.createInstance(exteriorImage.getColorModel(), exteriorImage.getData(), bounds);

			return buildImageRegions(exteriorImage, interiorImage, filteringPreferences, paddingX, paddingY);

		}

		else 
			return imageBuilder.build(exteriorImage, filteringPreferences);
	
	}

	protected RenderedImage buildImageRegions(RenderedImage exteriorImage, RenderedImage interiorImage, FilteringPreferences filteringPreferences, double paddingX, double paddingY) {

		return RectangularImage.createInstance(exteriorImage.getColorModel(), exteriorImage.getData(), imageBuilder.build(interiorImage, filteringPreferences).getData(), regionOfInterest, paddingX, paddingY);

	}

	public java.awt.geom.RectangularShape getRegionOfInterest() { return this.regionOfInterest; }

	public void setRegionOfInterest(java.awt.geom.RectangularShape regionOfInterest) { this.regionOfInterest = regionOfInterest; }

}