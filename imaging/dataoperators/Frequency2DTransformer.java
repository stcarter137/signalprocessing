package signalprocessing.imaging.dataoperators;

import signalprocessing.interpolation.DFTInterpolator;

abstract public class Frequency2DTransformer implements ComplexRasterTransformerI {

	public Frequency2DTransformer() {}

	public Object[] transform(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height, int transformKey) {

		if(transformKey == ComplexRasterTransformerI.REAL_TO_COMPLEX)
			return buildRealToComplexTransform(sourceDataBanks, shiftX, shiftY, width, height);

		else if(transformKey == ComplexRasterTransformerI.COMPLEX_TO_REAL)
			return buildComplexToRealTransform(sourceDataBanks, shiftX, shiftY, width, height);		

		else if(transformKey == ComplexRasterTransformerI.COMPLEX_TO_COMPLEX)
			return buildComplexToComplexTransform(sourceDataBanks, shiftX, shiftY, width, height);	

		throw new UnknownTransformKeyException();	

	}

	public Object[] shiftPhase(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height) {

		int numBands = sourceDataBanks.length;

		Object[] dataBanks = new Object[2 * sourceDataBanks.length];

		for(int j = 0; j < numBands; j++) {
			
			double[] sRe_k = (double[])sourceDataBanks[j];
			double[] sIm_k = new double[sRe_k.length];

			DFTInterpolator.dftShift(sRe_k, sIm_k, new int[] {width, height}, new double[] {shiftX, shiftY});

			dataBanks[2 * j] = sRe_k;
			dataBanks[2 * j + 1] = sIm_k;

		}

		return dataBanks;

	}

	protected Object[] buildRealToComplexTransform(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height) {

		int numBands = sourceDataBanks.length;

		int m = Frequency2DTransformer.log(width, 2);
		int n = Frequency2DTransformer.log(height, 2);

		Object[] dataBanks = new Object[2 * numBands];

		for(int j = 0; j < numBands; j++) {

			double[] sRe_k = (double[])sourceDataBanks[j];
			double[] sIm_k = new double[width * height];

			dataBanks[2 * j] = new double[width * height];
			dataBanks[2 * j + 1] = new double[width * height];

			double[] fRe_k = new double[2 * width * height];
			double[] fIm_k = new double[2 * width * height];

			buildTransform(sRe_k, sIm_k, fRe_k, fIm_k, m, n, shiftX, shiftY); 

			for(int k = 0; k < sRe_k.length; k++)
				((double[])dataBanks[2 * j])[k] = fRe_k[k]; 

			for(int k = 0; k < sIm_k.length; k++)
				((double[])dataBanks[2 * j + 1])[k] = fIm_k[k]; 			

		}

		return dataBanks;

	}

	protected Object[] buildComplexToRealTransform(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height) {

		int numBands = sourceDataBanks.length / 2;

		int m = Frequency2DTransformer.log(width, 2);
		int n = Frequency2DTransformer.log(height, 2);

		Object[] dataBanks = new Object[numBands];

		for(int j = 0; j < numBands; j++) {

			double[] sRe_k = (double[])sourceDataBanks[2 * j];
			double[] sIm_k = (double[])sourceDataBanks[2 * j + 1];

			dataBanks[j] = new double[width * height];

			double[] fRe_k = new double[2 * sRe_k.length];
			double[] fIm_k = new double[2 * sIm_k.length];

			buildTransform(sRe_k, sIm_k, fRe_k, fIm_k, m, n, shiftX, shiftY); 

			for(int k = 0; k < sRe_k.length; k++)
				((double[])dataBanks[j])[k] = fRe_k[k]; 

			dataBanks[j] = fRe_k;

		}

		return dataBanks;


	}	

	protected Object[] buildComplexToComplexTransform(Object[] sourceDataBanks, double shiftX, double shiftY, int width, int height) {

		int numBands = sourceDataBanks.length / 2;

		int m = Frequency2DTransformer.log(width, 2);
		int n = Frequency2DTransformer.log(height, 2);	
		
		Object[] dataBanks = new Object[sourceDataBanks.length];

		for(int j = 0; j < numBands; j++) {

			double[] sRe_k = (double[])sourceDataBanks[2 * j];
			double[] sIm_k = (double[])sourceDataBanks[2 * j + 1];

			dataBanks[2 * j] = new double[width * height];
			dataBanks[2 * j + 1] = new double[width * height];

			double[] fRe_k = new double[2 * width * height];
			double[] fIm_k = new double[2 * width * height];

			buildTransform(sRe_k, sIm_k, fRe_k, fIm_k, m, n, shiftX, shiftY);

			for(int k = 0; k < sRe_k.length; k++)
				((double[])dataBanks[2 * j])[k] = fRe_k[k]; 

			for(int k = 0; k < sIm_k.length; k++)
				((double[])dataBanks[2 * j + 1])[k] = fIm_k[k]; 	

		}

		return dataBanks;

	}	

	abstract public void buildTransform(double[] sRe_k, double[] sIm_k, double[] fRe_k, double[] fIm_k, int m, int n, double shiftX, double shiftY);	

	static public class FFTForwardTransformer extends Frequency2DTransformer {

		public FFTForwardTransformer() { super(); }

		public void buildTransform(double[] sRe_k, double[] sIm_k, double[] fRe_k, double[] fIm_k, int m, int n, double shiftX, double shiftY) { 	

			int M = (int)Math.pow(2, m);
			int N = (int)Math.pow(2, n);

			DFTInterpolator.dftShift(sRe_k, sIm_k, new int[] {M, N}, new double[] {shiftX, shiftY}); 
			DFTInterpolator.dftNDSolve(sRe_k, sIm_k, fRe_k, fIm_k, new int[] {m, n}, 2); 

		}

	}

	static public class IFFTBackwardTransformer extends Frequency2DTransformer {

		public IFFTBackwardTransformer() { super(); }		

		public void buildTransform(double[] sRe_k, double[] sIm_k, double[] fRe_k, double[] fIm_k, int m, int n, double shiftX, double shiftY) { 	

			int M = (int)Math.pow(2, m);
			int N = (int)Math.pow(2, n);

			DFTInterpolator.idftNDSolve(sRe_k, sIm_k, fRe_k, fIm_k, new int[] {m, n}, 2); 	
			DFTInterpolator.dftShift(fRe_k, fIm_k, new int[] {M, N}, new double[] {shiftX, shiftY}); 

		}

	}	

	static public int log(int x, int b) {

		if(x == b)
			return 1;

		else 
			return 1 + log(x / b, b);

	}	

}