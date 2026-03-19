package signalprocessing.imaging.dataoperators;

public interface ComplexRasterTransformerI {

	static public final int REAL_TO_REAL = 0x0F0F0F;

	static public final int REAL_TO_COMPLEX = 0x0E0E0E;

	static public final int COMPLEX_TO_REAL =  0x0D0D0D;

	static public final int COMPLEX_TO_COMPLEX = 0x0C0C0C;

	public Object[] transform(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height, int transformKey); 

	public Object[] shiftPhase(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height);

}