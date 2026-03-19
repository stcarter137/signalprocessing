package signalprocessing.imaging.builders;

import signalprocessing.computationalstatistics.SamplingManager;
import signalprocessing.computationalstatistics.DirichletSupportException;
import signalprocessing.computationalstatistics.ContinuousMultivariateDistribution;
import java.awt.image.RenderedImage;

public class ProbabilityCrossSectionBuilder extends DataImagingBuilder {

	protected double boundsX1;

	protected double boundsY1;

	protected double boundsX2;

	protected double boundsY2;

	protected ContinuousMultivariateDistribution distribution;

	public ProbabilityCrossSectionBuilder(ContinuousMultivariateDistribution distribution, 
										  int j,
										  int k,  
										  int[] conditionalIndices_k, 
										  double[] conditionalOutcomes_k, 	
										  double boundsX1,
										  double boundsY1, 
										  double boundsX2, 
										  double boundsY2, 
										  DataMapperI dataMapper) {
	
		this(distribution.conditionalBivariateInstance(j, k, conditionalIndices_k, conditionalOutcomes_k),
			 boundsX1,
			 boundsY1,
			 boundsX2,
			 boundsY2,
			 dataMapper);

	}

	public ProbabilityCrossSectionBuilder(ContinuousMultivariateDistribution distribution, 
										  int j,
										  int k,  	
										  double boundsX1,
										  double boundsY1, 
										  double boundsX2, 
										  double boundsY2, 
										  DataMapperI dataMapper) {
	
		this(distribution.marginalBivariateInstance(j, k),
			 boundsX1,
			 boundsY1,
			 boundsX2,
			 boundsY2,
			 dataMapper);

	}


	public ProbabilityCrossSectionBuilder(ContinuousMultivariateDistribution distribution, double boundsX1, double boundsY1, double boundsX2, double boundsY2, DataMapperI dataMapper) {

		super(dataMapper);

		this.distribution = distribution;

		this.boundsX1 = boundsX1;
		this.boundsY1 = boundsY1;

		this.boundsX2 = boundsX2;
		this.boundsY2 = boundsY2;

	}

	public void buildDataModel(double[] dataModel, RenderedImage sourceImage, FilteringPreferences preferences) {

		int width = sourceImage.getWidth();
		int height = sourceImage.getHeight();

		int size = width * height;

		for(int i = 0; i < size; i++) {

			double[] x_k = new double[] {boundsX1 + ((double)(i / width) / (double)width) * (boundsX2 - boundsX1), boundsY1 + ((double)(i % width) / (double)height) * (boundsY2 - boundsY1)};
		
			try { dataModel[i] = distribution.probabilityDensity(x_k); }
			catch(DirichletSupportException e) {}

		}

	}

	public ContinuousMultivariateDistribution getDistribution() { return distribution; }

	public void setDistribution(ContinuousMultivariateDistribution distribution) { this.distribution = distribution; }

	public double getBoundsX1() { return this.boundsX1; }

	public double getBoundsY1() { return this.boundsY1; }

	public double getBoundsX2() { return this.boundsX2; }

	public double getBoundsY2() { return this.boundsY2; }

	public void setBoundsX1(double boundsX1) { this.boundsX1 = boundsX1; }

	public void setBoundsY1(double boundsY1) { this.boundsY1 = boundsY1; }

	public void setBoundsX2(double boundsX2) { this.boundsX2 = boundsX2; }

	public void setBoundsY2(double boundsY2) { this.boundsY2 = boundsY2; }

}