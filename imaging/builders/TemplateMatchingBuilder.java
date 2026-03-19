package signalprocessing.imaging.builders;

import signalprocessing.imaging.dataoperators.ZMNCrossCorrelationOperator;
import signalprocessing.computationalstatistics.SamplingManager;
import java.awt.image.RenderedImage;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;
import java.awt.Color;

public class TemplateMatchingBuilder extends Image2DBuilder {

	protected ZMNCrossCorrelationOperator operator;

	public TemplateMatchingBuilder(RenderedImage templateImage, Rectangle2D.Double templateRegion, double scaleX, double scaleY) {

		this.operator = ZMNCrossCorrelationOperator.createInstance(templateImage, templateRegion, scaleX, scaleY);

	}

	public RenderedImage build(RenderedImage sourceImage, FilteringPreferences preferences) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		int templateWidth = operator.getTemplateWidth();
		int templateHeight = operator.getTemplateHeight();

		Object[] dataBanks = getDataBanks(sourceImage, width, height);

		RenderedImage destinationImage = RectangularImage.createInstance(dataBanks, sourceImage.getColorModel(), width, height, new Rectangle2D.Double(0, 0, width, height)); 

		int[] indices = preferences.getBandFilteringIndices();	
		Object[] correlationData = operator.operate(dataBanks, indices, width, height);

		int index = SamplingManager.maximumIndex((double[])correlationData[0]);

		int x = index % (width + templateWidth) - templateWidth;
		int y = index / (width + templateWidth) - templateHeight;

		drawMatchingRegion(destinationImage, new Rectangle2D.Double(x, y, templateWidth, templateHeight));

		return destinationImage;

	}

	protected void drawMatchingRegion(RenderedImage sourceImage, Rectangle2D matchingRegion) {

 		Graphics2D g2 = ((RectangularImage)sourceImage).createGraphics();

 		g2.setColor(new Color(0, 255, 255));
 		g2.draw(matchingRegion);	

	}

} 