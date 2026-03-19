package signalprocessing.imaging.builders;

public interface FilteringKeyI {

	public static final double[][] LAPLACIAN_EDGE_DETECTION_MASK = {{-.125, -.125, -.125}, {-.125, 1.0, -.125}, {-.125, -.125, -.125}};

	public static final int FISHEYE_PROJECTION_KEY = 0x000F00;

	public static final int INVERSE_STEREOGRAPHIC_PROJECTION_KEY = 0x000E00;

	public static final int STEREOGRAPHIC_PROJECTION_KEY = 0x000D00;

	public static final int IMAGE_DIFFERENCE_EDGE_DETECTION_KEY = 0x000C00;

	public static final int LAPLACIAN_EDGE_DETECTION_KEY = 0x000B00;

	public static final int GAUSSIAN_BLUR_KEY = 0x000A00;

	public static final int SHANNON_BLUR_KEY = 0x00A000;

	public static final int MAGNIFICATION_KEY = 0x00B000;

	public static final int TIME_INDEPENDENT_ILLUMINATION_SOURCE_KEY = 0x00C000;

	public static final int PARTIAL_DIFFERENTIAL_EQUATION_IMAGING_KEY = 0x00D000;

	public static final int LUMINANCE_COMPONENT_KEY = 0x00E000;

	public static final int BCHROMINANCE_COMPONENT_KEY = 0x00F000;

	public static final int RCHROMINANCE_COMPONENT_KEY = 0x0A0000;

	public static final int CHROMINANCE_COMPONENT_KEY = 0x0B0000;

	public static final int NO_FILTERING_KEY = 0x0C0000;

}