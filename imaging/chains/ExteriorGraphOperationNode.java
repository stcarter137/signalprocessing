package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.Image2DBuilder;
import signalprocessing.imaging.builders.RectangularImage;
import signalprocessing.imaging.builders.FilteringPreferences;
import java.awt.image.RenderedImage;

public class ExteriorGraphOperationNode extends ROIGraphOperationNode {

	public ExteriorGraphOperationNode (Image2DBuilder imageBuilder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences, RenderGraphNode parentNode, RenderGraphNode childNode) { super(imageBuilder, regionOfInterest, filteringPreferences, parentNode, childNode); }

	public ExteriorGraphOperationNode(Image2DBuilder builder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences, RenderGraphNode parentNode) { super(builder, regionOfInterest, filteringPreferences, parentNode); } 

	public ExteriorGraphOperationNode(Image2DBuilder builder, java.awt.geom.RectangularShape regionOfInterest, FilteringPreferences filteringPreferences) { super(builder, regionOfInterest, filteringPreferences); } 

	protected RenderedImage buildImageRegions(RenderedImage exteriorImage, RenderedImage interiorImage, FilteringPreferences filteringPreferences, double paddingX, double paddingY) {

		return RectangularImage.createInstance(exteriorImage.getColorModel(), imageBuilder.build(exteriorImage, filteringPreferences).getData(), interiorImage.getData(), regionOfInterest, paddingX, paddingY);

	}

}

