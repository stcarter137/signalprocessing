package signalprocessing.imaging.dataoperators;

abstract public class DataOperator {

	protected DataOperator() {}

	abstract public Object[] operate(Object[] sourceDataBanks, int[] indices, int width, int height);

}