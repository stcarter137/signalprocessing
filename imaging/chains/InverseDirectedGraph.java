package signalprocessing.imaging.chains;

import java.awt.image.RenderedImage;

public class InverseDirectedGraph {
	
	protected RenderGraphNode tail;

	public InverseDirectedGraph(RenderGraphSourceNode sourceNode) { 

		this.tail = sourceNode; 

	}

	public void add(RenderGraphNode node) {

		node.parentNode =  tail;
		tail.childNode = node;

		tail = node.getTail();

	}  

	public void insert(RenderGraphNode insertableNode, RenderGraphNode precedingNode ) {

		RenderGraphNode succeedingNode = precedingNode.childNode;

		precedingNode.childNode = insertableNode;

		if(succeedingNode != null)
			succeedingNode.parentNode = insertableNode;

		insertableNode.parentNode = precedingNode;
		
		if(succeedingNode != null)
			insertableNode.childNode = succeedingNode;

	}

	public void remove(RenderGraphNode node) {

		RenderGraphNode precedingNode = node.parentNode;
		RenderGraphNode succeedingNode = node.childNode;

		node.parentNode = null;
		node.childNode = null;

		if(precedingNode != null) {

			precedingNode.childNode = succeedingNode;

			if(succeedingNode != null)
				succeedingNode.parentNode = precedingNode;

		}

	}

	public RenderedImage pull() {  return tail.render(); }

}