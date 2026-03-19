package signalprocessing.imaging.dataoperators;

abstract public class DFTPolarOperator extends DFTDataOperator  {

	public DFTPolarOperator() { super(); }

	public Object[] builDFTComponent(Object[] sourceDataBanks, int width, int height, int mappingKey) {

		int numComplexBands = sourceDataBanks.length / 2;
		int NM = width * height;

		Object[] dataBanks = new Object[numComplexBands];

		for(int k =0; k < numComplexBands; k++)
			dataBanks[k] = new double[NM];

		ComplexNumberMappingI mapping = null;

		if(mappingKey == ComplexNumberMappingI.COMPLEX_MAGNITUDE)
			mapping = new ComplexNumberMappingI.MagnitudeMap();

		else if(mappingKey == ComplexNumberMappingI.COMPLEX_PHASE)
			mapping = new ComplexNumberMappingI.PhaseMap();

		for(int i = 0; i < numComplexBands; i++) {

			for(int m = 0; m < NM; m++) {

				double zRe_k = ((double[])sourceDataBanks[2 * i])[m]; 
				double zIm_k = ((double[])sourceDataBanks[2 * i + 1])[m];

				((double[])dataBanks[i])[m] = mapping.map(zRe_k, zIm_k);

			}
		
		}

		return dataBanks;

	}

	public Object[] operate(Object[] sourceDataBanks, int[] indices, int width, int height) {

		Object[] modifiedDataBanks = new Object[indices.length];

		for(int k = 0; k < modifiedDataBanks.length; k++)
			modifiedDataBanks[k] = sourceDataBanks[indices[k]];

		Object[] fourierDataBanks = forwardTransformer.transform(modifiedDataBanks, 0, 0, width, height, ComplexRasterTransformerI. REAL_TO_COMPLEX);		

		Object[] magnitudeDataBanks = builDFTComponent(fourierDataBanks, width, height, ComplexNumberMappingI.COMPLEX_MAGNITUDE);
		Object[] phaseDataBanks = builDFTComponent(fourierDataBanks, width, height, ComplexNumberMappingI.COMPLEX_PHASE);

		magnitudeOperation(magnitudeDataBanks);
		phaseOperation(phaseDataBanks);

		int NM = width * height;

		for(int i = 0; i < indices.length; i++) {

			for(int m = 0; m < NM; m++) {

				double zRe_k = ((double[])magnitudeDataBanks[i])[m] * Math.cos(((double[])phaseDataBanks[i])[m]);
				double zIm_k = ((double[])magnitudeDataBanks[i])[m] * Math.sin(((double[])phaseDataBanks[i])[m]);

				((double[])fourierDataBanks[2 * i])[m] = zRe_k ;
				((double[])fourierDataBanks[2 * i + 1])[m] = zIm_k ;

			}

		}				

		return inverseTransformer.transform(fourierDataBanks, 0, 0, width, height, ComplexRasterTransformerI.COMPLEX_TO_REAL);	

	}

	abstract protected void magnitudeOperation(Object[] magnitudeDataBanks);

	abstract protected void phaseOperation(Object[] phaseDataBanks);

}