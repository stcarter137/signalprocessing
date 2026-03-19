package signalprocessing.imaging.dataoperators;

import signalprocessing.interpolation.DFTInterpolator;

public class ConvolutionOperator extends DFTDataOperator {

	protected KernelEvaluatorI kernel;

	public ConvolutionOperator() { super(); }

	public ConvolutionOperator(KernelEvaluatorI kernel) { this.kernel = kernel; }

	public Object[] operate(Object[] sourceDataBanks, int[] indices, int width, int height) {

		Object[] modifiedDataBanks = new Object[indices.length];

		for(int k = 0; k < modifiedDataBanks.length; k++)
			modifiedDataBanks[k] = sourceDataBanks[indices[k]];

		Object[] fourierDataBanks = forwardTransformer.transform(modifiedDataBanks, 0, 0, width, height, ComplexRasterTransformerI. REAL_TO_COMPLEX);		

		dftConvolution(fourierDataBanks, width, height);

		return inverseTransformer.transform(fourierDataBanks,  0, 0, width, height, ComplexRasterTransformerI.COMPLEX_TO_REAL);	

	}

	public void dftConvolution(Object[] fourierDataBanks, int width, int height) {

		int numComplexBands = fourierDataBanks.length / 2;
		int NM = width * height;

		double[] filterRe_k = new double[NM];
		double[] filterIm_k = new double[NM];

		computeConvolutionFilter(filterRe_k, filterIm_k, width, height, 0);

		for(int i = 0; i < numComplexBands; i++) {

			double[] dataBankRe_k = (double[])(fourierDataBanks[2 * i]);
			double[] dataBankIm_k = (double[])(fourierDataBanks[2 * i + 1]);

			DFTInterpolator.dftSpectrumProduct(dataBankRe_k, dataBankIm_k, filterRe_k, filterIm_k, new int[] {width, height});

		}

	}

	protected void computeConvolutionFilter(double[] fRe_k, double[] fIm_k, int width, int height, int index) {

		evaluateGrid(fRe_k, fIm_k, width, height, width / 2, height / 2, index);

		double[] gRe_k = new double[2 * fRe_k.length];
		double[] gIm_k = new double[2 * fRe_k.length];

		int m = Frequency2DTransformer.log(width, 2);
		int n = Frequency2DTransformer.log(height, 2);

		DFTInterpolator.dftNDSolve(fRe_k, fIm_k, gRe_k, gIm_k, new int[] {m, n}, 2); 
		DFTInterpolator.dftShift(gRe_k, gIm_k, new int[] {width, height}, new double[] {width / 2, height / 2});

		for(int k = 0; k < fRe_k.length; k++)
			fRe_k[k] = gRe_k[k];

		for(int k = 0; k < fIm_k.length; k++)
			fIm_k[k] = gIm_k[k];		

	}

	protected void evaluateGrid(double[] fRe_k, double[] fIm_k, int width, int height, double offsetX, double offsetY, int index) {

		for(int k = 0; k < height; k++) 
			for(int j = 0; j < width; j++)
				fRe_k[width * k + j] =  kernel.evaluate(j, k, offsetX, offsetY, index);

	}	

}