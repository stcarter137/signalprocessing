package signalprocessing.imaging.io;

public interface MagicNumberI {

	public static final int JPEG_BYTES = 0xFFD8FF;

	public static final int PNG_BYTES = 0x89504E47;

	public static final int TIFF_1_BYTES = 0x49492A00;

	public static final int TIFF_2_BYTES = 0x4D4D002A;

	public static final int GIF_BYTES = 0x47494638;

	public static final int BMP_BYTES = 0x424D;

	public static final int TIFF_BIT_SHIFT = 0;

	public static final int PNG_BIT_SHIFT = 0;

	public static final int GIF_BIT_SHIFT = 0;

	public static final int JPEG_BIT_SHIFT = 8;

	public static final int BMP_BIT_SHIFT = 16;


}