package signalprocessing.imaging.dataoperators;

public interface ComplexNumberMappingI {

	public static final int COMPLEX_MAGNITUDE_SQUARED = 0xAFAFAF;

	public static final int COMPLEX_MAGNITUDE = 0xCECECE;

	public static final int COMPLEX_PHASE = 0xBDBDBD;

	abstract public double map(double zRe, double zIm);;

	public static class MagnitudeSquaredMap implements ComplexNumberMappingI {

		public MagnitudeSquaredMap() {}

		public double map(double zRe, double zIm) { return Math.pow(zRe, 2) + Math.pow(zIm, 2); }

	}

	public static class MagnitudeMap implements ComplexNumberMappingI {

		public MagnitudeMap() {}

		public double map(double zRe, double zIm) { return Math.sqrt(Math.pow(zRe, 2) + Math.pow(zIm, 2)); }


	}

	public static class PhaseMap implements ComplexNumberMappingI {

		public PhaseMap() {}

		public double map(double zRe, double zIm) { 

			double phase = Math.atan(zIm / zRe);

			if(zRe == 0 && zIm == 0)
				phase = 0;

			else if(zRe == 0.0 && zIm > 0.0)
				phase = Math.PI / 2.0;

			else if(zRe == 0.0 && zIm < 0.0)
				phase = 3.0 * Math.PI / 2.0;

			else if(zIm == 0.0 && zRe < 0.0)
				phase = Math.PI;

			else if(zRe < 0.0 && zIm > 0.0)
				phase = Math.PI + phase;

			else if(zRe < 0.0 && zIm < 0.0)
				phase = Math.PI + phase;

			else if(zRe > 0.0 && zIm < 0.0)
				phase = 2 * Math.PI + phase;

			return phase; 

		}

	}	

}


