package signalprocessing.computationalstatistics;
 
import signalprocessing.imaging.io.IIOImageAgent; 
import shamu.media.render.VertexReceptor;
import shamu.media.render.VertexSystem;
import shamu.media.render.Mesh;
import shamu.media.render.Plane;
import shamu.media.render.SceneLocale;
import shamu.media.render.SceneGraphAgent; 
import shamu.media.render.RenderNotifier;
import shamu.media.render.IndexedImageShader;
import shamu.media.render.Matrix3D;
import shamu.media.render.Matrix4D;
import shamu.media.render.TransformBranch;
import shamu.media.render.TextureMap;
import shamu.media.render.TextureAttributes;
import shamu.media.render.RenderingAttributes;
import shamu.media.render.RenderingConstantsI;
import shamu.media.render.PointLight;
import shamu.utils.swing.RenderingFrame;
import shamu.media.image.ImageIO;
import java.util.stream.DoubleStream;
import java.util.Arrays;


public class GraphicsContextVisitor implements ContextVisitorI {

	protected GraphicsConfiguration configuration;

	public GraphicsContextVisitor(GraphicsConfiguration configuration) { this.configuration = configuration; }

	public void visit(ContinuousMultivariateDistribution distribution) {

      	double[] probabilityData = buildProbabilityData(distribution, configuration.surfaceWidth, configuration.surfaceHeight, 256, 256);
     	VertexSystem vertexSystem  = buildVertexSystem(probabilityData, configuration.surfaceHeight, configuration.surfaceHeight, 256, 256);		

     	initializeShadingAttributes(vertexSystem);

		if(configuration.textureType == GraphicsConfiguration.GRID_TEXTURE)
			initializeGridTexture(vertexSystem);

     	SceneLocale locale = buildSceneGraphBranch(vertexSystem);

     	DoubleStream probabilityStream  = Arrays.stream(probabilityData);
     	VertexReceptor camera = buildCameraSystem(probabilityStream);
     	
     	SceneGraphAgent agent = buildSceneGraphAgent(camera, locale);
     	RenderingFrame frame = 	buildRenderingFrame(camera);

	  	agent.wakeup();
      	agent.start();
		agent.stop();

		frame.setVisible(true);

	}

	protected double[] buildProbabilityData(ContinuousMultivariateDistribution distribution, double realWidth, double realHeight, int gridCellsX, int gridCellsY) {

		double[] probabilityData = new double[gridCellsX * gridCellsY];

		double xcenter = realWidth / 2.0;
	  	double ycenter = realHeight / 2.0;

	  	for(int k = 0; k < gridCellsY; k++) {
			for(int j = 0; j < gridCellsX; j++) {

				double x = ((double)j / (double)gridCellsX) * realWidth - xcenter;
				double y = ((double)k / (double)gridCellsY) * realHeight - ycenter;

				probabilityData[k * gridCellsX + j] = distribution.probabilityDensity(new double[] {x, y});

			}

	  	}

		double max = Arrays.stream(probabilityData).max().getAsDouble();

      	for(int k = 0; k < probabilityData.length; k++)
      		probabilityData[k] = 32.0 * probabilityData[k] / max; 	

      	return probabilityData;	

	}

	protected VertexSystem buildVertexSystem(double[] probabilityData, double realWidth, double realHeight, int gridWidth, int gridHeight) {

      	Plane vertexProcedure = new shamu.media.render.Plane(0, 0, 0, -configuration.surfaceWidth / 2, -configuration.surfaceHeight / 2, configuration.surfaceWidth / 2, configuration.surfaceHeight / 2);
      	VertexSystem vertexSystem = new shamu.media.render.VertexSystem(vertexProcedure, 255, 255, RenderingConstantsI.INDEXED_PALLETTE_SHADING);

		Mesh mesh = (Mesh)vertexSystem.getGeometry();

		for(int k = 0; k < probabilityData.length; k++) {

			double x = (((k % gridWidth) - gridWidth / 2) / (double)gridWidth) * realWidth;
			double z = (((k / gridWidth) - gridHeight / 2) / (double)gridHeight) * realHeight;

			mesh.setVertex((float)x , -(float)probabilityData[k] , (float)z , 3 * k);

		}

		mesh.resetVertexNormals();

		return vertexSystem; 

	}

	protected VertexReceptor buildCameraSystem(java.util.stream.DoubleStream dataStream) {

		VertexReceptor camera = new VertexReceptor(ImageIO.FORMAT_PIXEL_INTERLEAVED, 800, 800);  

      	camera.setProjectionType(configuration.projectionType);
      	camera.setNearPlane(configuration.nearPlane);
      	camera.setFarPlane(configuration.farPlane);
      	camera.setFieldOfView(configuration.fieldOfView);
      	camera.setShutterSpeed(configuration.shutterSpeed);
      	camera.updateProjectionMatrix();
      	camera.setFocalLength(configuration.focalLength);
      	camera.setFStop(configuration.fstop);

      	return camera;

	}

	protected SceneLocale buildSceneGraphBranch(VertexSystem vertexSystem) {

      	shamu.media.render.SceneLocale locale = new shamu.media.render.SceneLocale();

      	TransformBranch[] branches = new TransformBranch[configuration.rotationSequence.length + 1];

      	for(int k = 0; k < configuration.rotationSequence.length; k++)
      		branches[k] = new TransformBranch(new Matrix4D(configuration.rotationSequence[k], 0.0f, 0.0f, 0.0f));

      	branches[branches.length - 1] = new TransformBranch(new Matrix4D(configuration.translateX, configuration.translateY, configuration.translateZ));

      	branches[0].addChild(vertexSystem);

      	for(int k = 1; k < branches.length; k++)
      		branches[k].addChild(branches[k -1]);

      	locale.addBranch(branches[branches.length - 1]);

      	return locale;

	}

	protected SceneGraphAgent buildSceneGraphAgent(VertexReceptor camera, SceneLocale locale) {

     	RenderNotifier notifier = new RenderNotifier();

     	initializeLights(notifier);

      	notifier.setSuperSamplingDimension(configuration.superSamplingDim);
      	notifier.addObserver(camera);

      	SceneGraphAgent agent = new SceneGraphAgent(notifier);
      	agent.addLocale(locale);

      	return agent;

	}

	protected RenderingFrame buildRenderingFrame(VertexReceptor camera) {

     	RenderingFrame frame = new RenderingFrame("PDF");

     	frame.setSize(800, 800);
      	frame.attachViewObject(camera);

      	return frame;

	}

	protected void initializeShadingAttributes(VertexSystem vertexSystem) {

      	RenderingAttributes renderingAttributes = vertexSystem.getRenderingAttributes();
    	renderingAttributes.setLocalShadingAttribute(RenderingConstantsI.COOK_TORRANCE_SHADING_ENABLED);

      	vertexSystem.setDiffuseCoefficientR(configuration.diffuseCoefficentR);
      	vertexSystem.setDiffuseCoefficientG(configuration.diffuseCoefficentG);
      	vertexSystem.setDiffuseCoefficientB(configuration.diffuseCoefficentB);

      	vertexSystem.setEmissiveCoefficientR(configuration.emissiveCoefficentR);
      	vertexSystem.setEmissiveCoefficientG(configuration.emissiveCoefficentR);
      	vertexSystem.setEmissiveCoefficientB(configuration.emissiveCoefficentR);

      	vertexSystem.setSpecularCoefficientR(configuration.specularCoefficentR);
      	vertexSystem.setSpecularCoefficientG(configuration.specularCoefficentG);
      	vertexSystem.setSpecularCoefficientB(configuration.specularCoefficentB);

	  	vertexSystem.setFresnelCoefficientR(configuration.fresnelCoefficentR);
      	vertexSystem.setFresnelCoefficientG(configuration.fresnelCoefficentG);
      	vertexSystem.setFresnelCoefficientB(configuration.fresnelCoefficentB);
      	
      	vertexSystem.setMicrofacetRoughness(configuration.microfacetRoughness);

	}

	protected void initializeLights(RenderNotifier notifier) {

     	PointLight primaryLight = new PointLight();

      	primaryLight.setIncidentEnergyR(configuration.incidentEnergyR);
      	primaryLight.setIncidentEnergyG(configuration.incidentEnergyG);
      	primaryLight.setIncidentEnergyB(configuration.incidentEnergyB);

      	primaryLight.setSourceX(configuration.lightSourcePositionX);
      	primaryLight.setSourceY(configuration.lightSourcePositionY);
      	primaryLight.setSourceZ(configuration.lightSourcePositionZ);

      	notifier.setLight(primaryLight, 0);

	}

	protected void initializeGridTexture(VertexSystem vertexSystem) {

		try {
      
      		RenderingAttributes ra = vertexSystem.getRenderingAttributes();
      		ra.setTexturingAttribute(RenderingConstantsI.TEXTURING_ENABLED);
	  
	  		java.awt.image.RenderedImage img1 =  new IIOImageAgent().readToRenderedImage(".", "wave_grid_8.png");

       		TextureMap heatMap = new TextureMap(img1);
			vertexSystem.setTextureMap(heatMap, TextureMap.BASE_TEXTURE_FLAG);

			TextureAttributes ta = vertexSystem.getTextureAttributes(TextureMap.BASE_TEXTURE_FLAG);
			Matrix3D tmatrix = ta.getTextureMatrixAttribute();

			tmatrix.setElement(0, 0, 70.0f);
			tmatrix.setElement(1, 1, 70.0f);


		} catch(Exception e) {}

  	}

}