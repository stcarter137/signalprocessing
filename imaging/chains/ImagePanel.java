package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.Image2DBuilder;
import signalprocessing.imaging.builders.ImageScaleBuilder;
import signalprocessing.imaging.builders.FilteringPreferences;
import java.awt.image.RenderedImage;
import java.awt.Graphics;

abstract public class ImagePanel extends javax.swing.JPanel {

	public static final int MAX_WIDTH = 1024;

	public static final int MAX_HEIGHT = 8400;

	protected RenderGraphSourceNode sourceNode;

	protected InverseDirectedGraph renderGraph;

	protected FilteringPreferences filteringPreferences;

	protected ImagePanel(FilteringPreferences filteringPreferences) { 

		super();

		this.filteringPreferences = filteringPreferences; 

	}

	public ImagePanel(RenderedImage sourceImage, FilteringPreferences filteringPreferences) { 

		super(); 

		this.filteringPreferences = filteringPreferences;

		this.sourceNode = new RenderGraphSourceNode(sourceImage);
		this.renderGraph = new InverseDirectedGraph(this.sourceNode);

		this.renderGraph.add(createScalingNode());

	}

	public void setSourceImage(RenderedImage sourceImage) {

		this.sourceNode = new RenderGraphSourceNode(sourceImage);
		this.renderGraph = new InverseDirectedGraph(this.sourceNode);

		this.renderGraph.add(createScalingNode());

	}

	public void addImageOperation(Image2DBuilder builder) {

		RenderGraphOperationNode operationNode = new RenderGraphOperationNode(builder, filteringPreferences);

		renderGraph.add(operationNode);	

	}

	public void addImageOperation(Image2DBuilder builder, java.awt.geom.RectangularShape regionOfInterest, int topologyKey) {

		RenderGraphOperationNode operationNode = new RenderGraphOperationNode(builder, filteringPreferences);

		if(regionOfInterest != null) {

			operationNode = ROIGraphOperationNode.createInstance(builder, regionOfInterest, topologyKey, filteringPreferences);

		}

		renderGraph.add(operationNode);	

	}

	abstract public void paintComponent(Graphics g);

	abstract public void autosize();

	public RenderGraphOperationNode createScalingNode() {

		double[] scaleFactor = new double[] {1.0f, 1.0f};

		computeMagnification(scaleFactor);

		Image2DBuilder imageBuilder = new ImageScaleBuilder(scaleFactor);

		return new RenderGraphOperationNode(imageBuilder, filteringPreferences);

	}

	public void computeMagnification(double[] scaleFactor) {

		RenderedImage sourceImage = sourceNode.getSourceImage();

		double width = (double)sourceImage.getWidth();
		double height = (double)sourceImage.getHeight();

		double scaled_width = MAX_WIDTH;
		double scaled_height = MAX_HEIGHT;

		if(width > scaled_width && width >= height) {

			scaleFactor[0] = scaled_width / width;
			scaleFactor[1] = scaleFactor[0];

		}

		else if(height > scaled_height) {

			scaleFactor[1] = scaled_height / height;
			scaleFactor[0] = scaleFactor[1];

		}

	}

}
