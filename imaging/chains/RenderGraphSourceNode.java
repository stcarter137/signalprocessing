package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.RectangularImage;
import java.awt.image.RenderedImage;

public class RenderGraphSourceNode extends RenderGraphNode {
	
	protected RenderedImage sourceImage;

	public RenderGraphSourceNode(RenderedImage sourceImage) { 

		super();

		this.sourceImage = RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), sourceImage.getWidth(), sourceImage.getHeight()); 

	}

	public RenderedImage render() { return this.sourceImage; }

	public RenderedImage getSourceImage() { return this.sourceImage; }

	public void setSourceImage(RenderedImage sourceImage) { this.sourceImage = sourceImage; }

}