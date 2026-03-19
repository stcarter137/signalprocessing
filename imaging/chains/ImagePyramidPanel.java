package signalprocessing.imaging.chains;

import signalprocessing.imaging.builders.FilteringPreferences;
import java.awt.geom.AffineTransform;
import java.awt.image.RenderedImage;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;

public class ImagePyramidPanel extends ImagePanel {

	public static final int GAUSSIAN_PYRAMID = 0;

	public static final int LAPLACIAN_PYRAMID = 1;

	protected int pyramidIndex = GAUSSIAN_PYRAMID;

	protected ImagePyramidManager pyramidManager = null;

	protected Object[] resolutionImages = new Object[7];

	public ImagePyramidPanel(RenderedImage sourceImage, FilteringPreferences filteringPreferences) { 

		super(sourceImage, filteringPreferences); 

		this.pyramidManager = new ImagePyramidManager(this.renderGraph);

	}

	public void paintComponent(Graphics g) {

		Graphics2D g2 = (Graphics2D)g;

		g2.setColor(new Color(0, 0, 0));

		g2.fillRect(0, 0, getWidth(), getHeight());

		RenderedImage[] baseResolution = (RenderedImage[])resolutionImages[pyramidIndex];

		g2.drawRenderedImage(baseResolution[pyramidIndex], java.awt.geom.AffineTransform.getTranslateInstance(0, 0));

		recursivePaint(g2, pyramidIndex + 1, 0, baseResolution[pyramidIndex].getHeight(), baseResolution[pyramidIndex].getWidth() / 2, baseResolution[pyramidIndex].getHeight() / 2);

	}


	public void recursivePaint(Graphics2D g2, int resolutionIndex, double x, double y, double width, double height) {

		if(resolutionIndex < resolutionImages.length) {

			RenderedImage[] currentResolution = (RenderedImage[])resolutionImages[resolutionIndex];

			g2.drawRenderedImage(currentResolution[pyramidIndex], java.awt.geom.AffineTransform.getTranslateInstance(x, y));

			recursivePaint(g2, resolutionIndex + 1, x + width, y + height / 2 , width / 2, height / 2);

		}

	}

	public void autosize() {
		
		this.pyramidManager.resolutionDecomposition(this.resolutionImages);	

		RenderedImage[] baseResolution = (RenderedImage[])resolutionImages[0];

		Dimension dim = new Dimension(baseResolution[0].getWidth(), 3 * (baseResolution[0].getHeight() / 2));

		setPreferredSize(dim);

	}	

}
