package signalprocessing.imaging.dataoperators;

abstract public class DFTDataOperator extends DataOperator {

	protected final ComplexRasterTransformerI forwardTransformer = new Frequency2DTransformer.FFTForwardTransformer();

	protected final ComplexRasterTransformerI inverseTransformer = new Frequency2DTransformer.IFFTBackwardTransformer();		

	protected DFTDataOperator() { super(); }

}