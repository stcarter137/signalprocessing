	package signalprocessing. imaging.builders;

	import java.awt.image.RenderedImage;

	public interface CoordinateSystemI {

		public void set(RenderedImage image, double[] data, double[] extrema);

	}