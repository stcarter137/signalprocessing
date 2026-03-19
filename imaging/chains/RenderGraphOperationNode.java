package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.Image2DBuilder;
import signalprocessing.imaging.builders.FilteringPreferences;
import java.awt.image.RenderedImage;

public class RenderGraphOperationNode extends RenderGraphNode {
	
	protected FilteringPreferences filteringPreferences;

	protected Image2DBuilder imageBuilder;

	public RenderGraphOperationNode(Image2DBuilder imageBuilder, FilteringPreferences filteringPreferences, RenderGraphNode parentNode, RenderGraphNode childNode) {

		super(parentNode, childNode);

		this.imageBuilder = imageBuilder;
		this.filteringPreferences = filteringPreferences;

	}

	public RenderGraphOperationNode(Image2DBuilder builder,FilteringPreferences filteringPreferences, RenderGraphNode parentNode) { this(builder, filteringPreferences, parentNode, null); } 

	public RenderGraphOperationNode(Image2DBuilder builder, FilteringPreferences filteringPreferences) { this(builder, filteringPreferences, null, null); } 

	public RenderedImage render() { 

		return imageBuilder.build(parentNode.render(), filteringPreferences); 

	}

	public FilteringPreferences getFilteringPreferences() { return this.filteringPreferences; }

	public Image2DBuilder getImageBuilder() { return this.imageBuilder; }

	public void setFilteringPreferences(FilteringPreferences filteringPreferences) { this.filteringPreferences = filteringPreferences; }

	public void setImageBuilder(Image2DBuilder imageBuilder) { this.imageBuilder = imageBuilder; }

}