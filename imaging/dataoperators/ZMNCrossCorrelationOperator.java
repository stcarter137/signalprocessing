package signalprocessing.imaging.dataoperators;

import signalprocessing.computationalstatistics.SamplingManager;
import signalprocessing.imaging.builders.ImageScaleBuilder;
import signalprocessing.imaging.builders.RectangularImage;
import signalprocessing.imaging.builders.FilteringPreferences;
import java.awt.image.Raster;
import java.awt.image.ColorModel;
import java.awt.image.RenderedImage;
import java.awt.geom.Rectangle2D;

public class ZMNCrossCorrelationOperator extends DataOperator {

	protected Object[] templateData;

	protected double[] templateMeans;

	protected double[] templateVariances;

	protected int templateWidth;

	protected int templateHeight;

	protected ZMNCrossCorrelationOperator(Object[] templateData, int templateWidth, int templateHeight) {

		this.templateData = templateData;

		this.templateWidth = templateWidth; 
		this.templateHeight = templateHeight;

 		this.templateMeans = new double[templateData.length];
 		this.templateVariances = new double[templateData.length];

		for(int p = 0; p < templateData.length; p++) {

			this.templateMeans[p] = SamplingManager.mean((double[])this.templateData[p]);
			this.templateVariances[p] = SamplingManager.variance((double[])this.templateData[p]); 

		}

	}

	public static ZMNCrossCorrelationOperator createInstance(RenderedImage sourceImage, double resolutionFactorX, double resolutionFactorY) {

		ColorModel colorModel = sourceImage.getColorModel();

		RenderedImage scaledTemplateImage = new ImageScaleBuilder(resolutionFactorX, resolutionFactorY).build(sourceImage, new FilteringPreferences());

		int numComponents = colorModel.getNumColorComponents();		

		int templateWidth = (int)(resolutionFactorX * sourceImage.getWidth());
		int templateHeight = (int)(resolutionFactorY * sourceImage.getHeight());

		Object[] templateData = new Object[numComponents];

		for(int i = 0; i < numComponents; i++) 
			templateData[i] = new double[templateWidth * templateHeight];

		Raster templateRaster = scaledTemplateImage.getData();

		for(int i = 0; i < numComponents; i++) 
			templateRaster.getSamples(0, 0, templateWidth, templateHeight, i, (double[])templateData[i]);

		return new ZMNCrossCorrelationOperator(templateData, templateWidth, templateHeight);

	}

	public static ZMNCrossCorrelationOperator createInstance(RenderedImage sourceImage, Rectangle2D.Double templateRegion, double resolutionFactorX, double resolutionFactorY) {

		RenderedImage subImage = RectangularImage.createInstance(sourceImage.getColorModel(), sourceImage.getData(), templateRegion);

		return ZMNCrossCorrelationOperator.createInstance(subImage, resolutionFactorX, resolutionFactorY);

	}

	public double zmnCrossCorrelation(double[] sourceDataBank, int width, int height, int u, int v, int index) {

		double correlation = 0.0;

		Rectangle2D.Double boundary = new Rectangle2D.Double(u - templateWidth, v - templateWidth, templateWidth, templateHeight);

		double windowMean = SamplingManager.mean(sourceDataBank, width, height, boundary);
		double windowVariance = SamplingManager.variance(sourceDataBank, width, height, boundary);

		if(windowVariance != 0.0) {

			double[] templateDataBank = (double[])templateData[index];

			for(int k = 0; k < templateHeight; k++) {
				for(int j = 0; j < templateWidth; j++) { 
					
					try { correlation += ((sourceDataBank[width * (v - templateHeight+ k) + u - templateWidth + j] - windowMean) * (templateDataBank[templateWidth * k + j] - this.templateMeans[index])); }					
					catch(Exception e) {}

				}

			}

			correlation =  correlation / (templateWidth * templateHeight * Math.sqrt(windowVariance * this.templateVariances[index]));

		}

		return correlation;

	}

	public Object[] operate(Object[] sourceDataBanks, int[] indices, int width, int height) {

		Object[] correlationData = new Object[1];

		int U = width + templateWidth;
		int V = height + templateHeight;

		correlationData[0] = new double[U * V];

		for(int v = 0; v < V; v++)
			for(int u = 0; u < U; u++)
				((double[])correlationData[0])[U * v + u] = zmnCrossCorrelation((double[])sourceDataBanks[0], width, height, u, v, indices[0]);				

		return correlationData;

	}

/*



	public double[] crossCorrelation(double[] sourceDataBank, int width, int height) {

		Object[] fourierDataBanks = forwardTransformer.transform(new Object[] {sourceDataBank}, 0, 0, width, height, ComplexRasterTransformerI. REAL_TO_COMPLEX);	

		dftCrossCorrelation(fourierDataBanks, width, height);

		return (double[])inverseTransformer.transform(fourierDataBanks,  0, 0, width, height, ComplexRasterTransformerI.COMPLEX_TO_REAL)[0];	


	}


	public void dftCrossCorrelation(Object[] fourierDataBanks, int width, int height) {

		int NM = width * height;

		double[] filterRe_k = new double[NM];
		double[] filterIm_k = new double[NM];

		computeNormalizedTemplateDFT(filterRe_k, filterIm_k, width, height);

		double[] dataBankRe_k = (double[])(fourierDataBanks[0]);
		double[] dataBankIm_k = (double[])(fourierDataBanks[1]);

		DFTInterpolator.dftCrossCorrelationProduct(dataBankRe_k, dataBankIm_k, filterRe_k, filterIm_k, new int[] {width, height});

	}

	public void computeNormalizedTemplateDFT(double[] fRe_k, double[] fIm_k, int width, int height) {

//		int size = ((double[])templateData[0]).length;

		for(int u = 0; u < templateWidth; u++) 
			for(int v = 0; v < templateHeight; v++)
				fRe_k[width * v + u] = ((double[])templateData[0])[templateWidth * v + u] - templateMeans[0];

		double[] gRe_k = new double[2 * fRe_k.length];
		double[] gIm_k = new double[2 * fRe_k.length];

		int m = Frequency2DTransformer.log(width, 2);
		int n = Frequency2DTransformer.log(height, 2);

		DFTInterpolator.dftNDSolve(fRe_k, fIm_k, gRe_k, gIm_k, new int[] {m, n}, 2); 

		for(int k = 0; k < fRe_k.length; k++)
			fRe_k[k] = gRe_k[k];

		for(int k = 0; k < fIm_k.length; k++)
			fIm_k[k] = gIm_k[k];	



	}


	public Object[] operate(Object[] sourceDataBanks, int[] indices, int width, int height) {

		Object[] correlationData = new Object[1];

		int U = width + templateWidth;
		int V = height + templateHeight;

		double[] shiftedDataBank = new double[U * V];

		for(int u = templateWidth; u < U; u++) 
			for(int v = templateHeight; v < V; v++) 
				shiftedDataBank[U * v + u] = ((double[])sourceDataBanks[0])[width * (v - templateHeight) + (u - templateWidth)] / (U * V);

		correlationData[0] = crossCorrelation(shiftedDataBank, U, V) ;

		return correlationData;

	}

	public double windowVariance(double[] sourceDataBank, int u, int v, int width, int height) {

		Rectangle2D.Double boundary = new Rectangle2D.Double(u - templateWidth, v - templateWidth, templateWidth, templateHeight);

		double windowMean = SamplingManager.mean(sourceDataBank, width, height, boundary);
		
		return SamplingManager.variance(sourceDataBank, width, height, boundary);

	}
	



*/

	public Object[] getTemplateData() { return this.templateData; }

	public double[] getTemplateMeans() { return this.templateMeans; }

	public double[] getTemplateVariances() { return this.templateVariances; }

	public int getTemplateWidth() { return this.templateWidth; }

	public int getTemplateHeight() { return this.templateHeight; }

	public void setTemplateData(Object[] templateData) { this.templateData = templateData; }

	public void setTemplateMeans(double[] templateMeans) { this.templateMeans = templateMeans; }

	public void setTemplateVariances(double[] templateVariances) { this.templateVariances = templateVariances; }

	public void setTemplateWidth(int templateWidth) { this.templateWidth = templateWidth; }

	public void setTemplateHeight(int templateHeight) { this.templateHeight = templateHeight; }

}