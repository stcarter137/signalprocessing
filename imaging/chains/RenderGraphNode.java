package signalprocessing.imaging.chains;

import java.awt.image.RenderedImage;

public abstract class RenderGraphNode {

	protected RenderGraphNode parentNode;

	protected RenderGraphNode childNode;

	protected RenderGraphNode() { this(null, null); }

	protected RenderGraphNode(RenderGraphNode parentNode, RenderGraphNode childNode) {

		this.parentNode = parentNode;
		this.childNode = childNode;

	}

	protected RenderGraphNode(RenderGraphNode parentNode) { this(parentNode, null); }

	public RenderGraphNode getTail() {

		if(childNode == null) 
			return this;
		else
			return childNode.getTail();

	}

	abstract public RenderedImage render();

}