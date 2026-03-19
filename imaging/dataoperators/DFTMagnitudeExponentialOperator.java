package signalprocessing.imaging.dataoperators;

public class DFTMagnitudeExponentialOperator extends DFTPolarOperator {

	protected double exponent;

	public DFTMagnitudeExponentialOperator(double exponent) { 

		super(); 

		this.exponent = exponent;

	}

	protected void magnitudeOperation(Object[] magnitudeDataBanks) {

		for(Object obj : magnitudeDataBanks) {

			double[] dataBank = (double[])obj;

			for(int k = 0; k < dataBank.length; k++)
				dataBank[k] = Math.pow(dataBank[k], exponent); 

		}

	}

	protected void phaseOperation(Object[] phaseDataBanks) {}


}