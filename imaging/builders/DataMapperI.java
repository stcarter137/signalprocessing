package signalprocessing.imaging.builders;

import java.awt.image.RenderedImage;

public interface DataMapperI {

	public static int CARTESIAN_COORDINATE_SYSTEM_KEY = 0x0000E0;

	public static int BARYCENTRIC_COORDINATE_SYSTEM_KEY = 0x0000F0;

	public RenderedImage mapDataToImage(double[] data, int width, int height);

}