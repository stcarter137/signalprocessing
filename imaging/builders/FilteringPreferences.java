package signalprocessing.imaging.builders;

public class FilteringPreferences {

	public static final int BICUBIC_HERMITE_INTERPOLATION = 0x00CB00;

	public static final int LAGRANGE_INTERPOLATION = 0x00DC00;

	public static final int NEAREST_NEIGHBOR_INTERPOLATION = 0x00ED00;

	public static final int GRAY_SCALE_FORMAT = 0x000000;

	public static final int NATIVE_FORMAT = 0x000001;

	public static final int CHROMINANCE_AS_GRAY_SCALE = 0x00001F;

	public static final int CHROMINANCE_BIT_MASKED = 0x00001E;

	public static final int PDE_PHYSICAL_SOURCE_ENABLED = 0x0A00A0;

	public static final int PDE_PHYSICAL_SOURCE_DISABLED = 0x0B00B0;

	protected int key;

	protected int YCC_renderingHint = CHROMINANCE_BIT_MASKED;

	protected int format = NATIVE_FORMAT;

	protected int interpolationType = LAGRANGE_INTERPOLATION;

	protected int interpolatingPolynomialDegree = 3;

	protected double magnificationFactorX = 4.5;

	protected double magnificationFactorY = 4.5;

	protected int stereographicProjectionParity = 1;

	protected double stereographicProjectionRadius = 1.0;

	protected double stereographicProjectionZenith = Math.PI;

	protected int sphericalProjectionOrientation = 0;

	protected double sphericalProjectionFocalDistance = 1.0;

	protected double imageDifferenceVariance = 4.0;

	protected double imageBrighteningThreshold = 0.45;

	protected double illuminationSourceDuration = 512.2;

	protected double illuminationSourceIncrement = .5;

	protected double[] pdeBandAttenuators = new double[] {1.0, 1.0, 1.0, 1.0};

	protected int initialDataEncoding = 0xF0;

	protected int physicalSourceState = PDE_PHYSICAL_SOURCE_DISABLED;

	protected double elapsedTime = 62.6;

	protected double gaussianKernelVariance = 64.0;

	protected double shannonKernelWavelength = 8.0;

	protected double roiPaddingX = 0;

	protected double roiPaddingY = 0;

	protected int boxKernelHalfSpanX = 3;

	protected int boxKernelHalfSpanY = 3;

	protected int[] bandFilteringIndices = new int[] {0,1,2};

	public FilteringPreferences() {}

	public FilteringPreferences(int key) { this.key = key; }

	//public Image2DBuilder getBuilderInstance(java.util.HashMap<Integer, Image2DBuilder> map) { return map.get(this.key); }

	public int getInterpolationType() { return this.interpolationType; }

	public int getInterpolatingPolynomialDegree() { return this.interpolatingPolynomialDegree; }

	public double getMagnificatonFactorX() { return this.magnificationFactorX; }

	public double getMagnificatonFactorY() { return this.magnificationFactorY; }

	public double getStereographicProjectionRadius() { return this.stereographicProjectionRadius; }

	public double getStereographicProjectionZenith() { return this.stereographicProjectionZenith; }

	public int getSphericalProjectionOrientation() { return this.sphericalProjectionOrientation; }

	public double getSphericalProjectionFocalDistance() { return this.sphericalProjectionFocalDistance; }

	public double getImageDifferenceVariance() { return this.imageDifferenceVariance; }

	public double getImageBrighteningThreshold() { return this.imageBrighteningThreshold; }

	public double getIlluminationSourceDuration() { return this.illuminationSourceDuration; }

	public double getIlluminationSourceIncrement() { return this.illuminationSourceIncrement; }

	public double getElapsedTime() { return this.elapsedTime; }

	public double[] getPDEBandAttenuators() { return this.pdeBandAttenuators; }

	public int getPhysicalSourceState() { return this.physicalSourceState; }

	public int getInitialDataEncoding() { return this.initialDataEncoding; }

	public double getGaussianKernelVariance() { return this.gaussianKernelVariance; }

	public double getShannonKernelWavelength() { return this.shannonKernelWavelength; }

	public double getROIPaddingX() { return this.roiPaddingX; }

	public double getROIPaddingY() { return this.roiPaddingY; }

	public int getBoxKernelHalfSpanX() { return this.boxKernelHalfSpanX; }

	public int getBoxKernelHalfSpanY() { return this.boxKernelHalfSpanY; }

	public int getKey() { return this.key; }

	public int getFormat() { return this.format; }

	public int getYCC_RenderingHint() { return this.YCC_renderingHint; }

	public int getStereographicProjectionParity() { return this.stereographicProjectionParity; }

	public int[] getBandFilteringIndices() { return bandFilteringIndices; }

	public void setStereographicProjectionRadius(double stereographicProjectionRadius) { this.stereographicProjectionRadius = stereographicProjectionRadius; }

	public void setStereographicProjectionZenith(double stereographicProjectionZenith) { this.stereographicProjectionZenith= stereographicProjectionZenith; }

	public void setSphericalProjectionOrientation(int sphericalProjectionOrientation) { this.sphericalProjectionOrientation = sphericalProjectionOrientation; }

	public void setSphericalProjectionFocalDistance(double sphericalProjectionFocalDistance) { this.sphericalProjectionFocalDistance = sphericalProjectionFocalDistance; }

	public void setImageDifferenceVariance(double imageDifferenceVariance) { this.imageDifferenceVariance = imageDifferenceVariance; }

	public void setImageBrighteningThreshold(double imageBrighteningThreshold) { this.imageBrighteningThreshold = imageBrighteningThreshold; }

	public void setIlluminationSourceDuration(double illuminationSourceDuration) { this.illuminationSourceDuration = illuminationSourceDuration; }

	public void setIlluminationSourceIncrement(double illuminationSourceIncrement) { this.illuminationSourceIncrement = illuminationSourceIncrement; }

	public void setPDEBandAttenuators(double[] pdeBandAttenuators) { this.pdeBandAttenuators = pdeBandAttenuators; }

	public void setInitialDataEncoding(int initialDataEncoding ) { this.initialDataEncoding = initialDataEncoding; }

	public void setPhysicalSourceState(int physicalSourceState) { this.physicalSourceState = physicalSourceState; }

	public void setElapsedTime(double elapsedTime) { this.elapsedTime = elapsedTime; }

	public void setGaussianKernelVariance(double gaussianKernelVariance) { this.gaussianKernelVariance = gaussianKernelVariance; }

	public void setShannonKernelWavelength(double shannonKernelWavelength) { this.shannonKernelWavelength = shannonKernelWavelength; }

	public void setROIPaddingX(double roiPaddingX) { this.roiPaddingX = roiPaddingX; }

	public void setROIPaddingY(double roiPaddingY) { this.roiPaddingY = roiPaddingY; }

	public void setBoxKernelHalfSpanX(int boxKernelHalfSpanX) { this.boxKernelHalfSpanX = boxKernelHalfSpanX; }

	public void setBoxKernelHalfSpanY(int boxKernelHalfSpanY) { this.boxKernelHalfSpanY = boxKernelHalfSpanY; }

	public void setKey(int key) { this.key = key; }

	public void setFormat(int format) { this.format = format; }

	public void setStereographicProjectionRadius(int stereographicProjectionParity) { this.stereographicProjectionParity = stereographicProjectionParity; }

	public void setMagnficationFactorX(double magnificationFactorX) { this.magnificationFactorX = magnificationFactorX; }

	public void setMagnficationFactorY(double magnificationFactorY) { this.magnificationFactorY = magnificationFactorY; }

	public void setInterpolatingPolynomialDegree(int interpolatingPolynomialDegree) { this.interpolatingPolynomialDegree = interpolatingPolynomialDegree; }

	public void setInterpolationType(int interpolationType) { this.interpolationType = interpolationType; }

	public void setBandFilteringIndices(int[] bandFilteringIndices) { this.bandFilteringIndices = bandFilteringIndices; }

}