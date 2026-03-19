package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.FilteringPreferences;
import signalprocessing.imaging.io.IIOImageAgent;
import java.awt.geom.AffineTransform;
import java.awt.image.RenderedImage;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class ImageGraphPanel extends ImagePanel {

	protected RenderedImage filteredImage;

	public ImageGraphPanel(RenderedImage sourceImage, FilteringPreferences filteringPreferences) { 	super(sourceImage, filteringPreferences); }

	public ImageGraphPanel(FilteringPreferences filteringPreferences) { super(filteringPreferences); }

	public void paintComponent(Graphics g) {

		Graphics2D g2 = (Graphics2D)g;

		g2.drawRenderedImage(filteredImage, java.awt.geom.AffineTransform.getTranslateInstance(0, 0));

	}

	public void autosize() {	

		filteredImage = renderGraph.pull();	

		Dimension dim = new Dimension(filteredImage.getWidth(), filteredImage.getHeight());

		setPreferredSize(dim);

	}	

	public RenderedImage getFilteredImage() { return filteredImage; }

}
	