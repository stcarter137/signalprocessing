package signalprocessing.imaging.builders;

import signalprocessing.partialdifferentialequations.PartialDifferentialEquation;
import signalprocessing.partialdifferentialequations.PartialDifferentialEquationSolver;
import signalprocessing.partialdifferentialequations.PhysicalSource;
import signalprocessing.partialdifferentialequations.ResolutionContext;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;

public class PDESnapshotBuilder extends DataImagingBuilder {

	protected static int PDE_INITIAL_FUNCTION = 0x0000A0;

	protected static int PDE_INITIAL_DIFFERENTIAL= 0x0000B0;

	protected PartialDifferentialEquation equation;

	public PDESnapshotBuilder(PartialDifferentialEquation equation, DataMapperI dataMapper) {

		super(dataMapper);

		this.equation = equation;

	}

	public void buildDataModel(double[] dataModel, RenderedImage sourceImage, FilteringPreferences preferences) {

		Raster sourceRaster = sourceImage.getData();

		double elapsedTime = preferences.getElapsedTime();
		int physicalSourceState = preferences.getPhysicalSourceState();

		setInitialPDEArray(sourceRaster, 2, PDESnapshotBuilder.PDE_INITIAL_FUNCTION);
		setInitialPDEArray(sourceRaster, 1, PDESnapshotBuilder.PDE_INITIAL_DIFFERENTIAL);

		if(physicalSourceState == FilteringPreferences.PDE_PHYSICAL_SOURCE_ENABLED)
			setPhysicalSource(sourceRaster, 0, dataModel, elapsedTime);

		System.out.println("hello");

		equation.solution(dataModel, elapsedTime);	

		System.out.println("two");

	}

	protected void setInitialPDEArray(Raster sourceRaster, int index, int key) {

		int width = sourceRaster.getWidth();
		int height = sourceRaster.getHeight();

		double[] samples = new double[width * height];

		bandSamples(sourceRaster, samples, index);

		if(key == PDESnapshotBuilder.PDE_INITIAL_FUNCTION) 
			equation.setInitialFunction(samples);

		else if(key == PDESnapshotBuilder.PDE_INITIAL_DIFFERENTIAL)
			equation.setInitialPartialT(samples);

	}

	protected void setPhysicalSource(Raster sourceRaster, int index, double[] solutionData, double elapsedTime ) {

		double[] omega = equation.getOmega();

		PartialDifferentialEquationSolver solver = equation.getSolver();

		ResolutionContext context = solver.createResolutionContext(equation, solutionData, elapsedTime);

		PhysicalSource.ImageSourceMap physicalSource = new PhysicalSource.ImageSourceMap(context, omega, 0.0);
		physicalSource.set(sourceRaster, index);

		equation.setSourceMap(physicalSource);

	}

	public PartialDifferentialEquation getEquation() { return this.equation; }

	public void setEquation(PartialDifferentialEquation equation) { this.equation = equation; }

}