package signalprocessing.partialdifferentialequations;

/*import shamu.media.render.*;
import shamu.utils.swing.RenderingFrame;
import shamu.media.image.ImageIO;
import shamu.media.render.VertexReceptor;
import shamu.media.render.RenderNotifier;
import shamu.media.render.PointLight;
import shamu.media.render.Plane;
import shamu.media.render.RenderingAttributes;
import shamu.media.render.SceneLocale;
import shamu.media.render.VertexSystem;
import shamu.media.render.Mesh;
import shamu.media.render.TransformBranch;
import shamu.media.render.SceneGraphBranch;
import shamu.media.render.SceneGraphAgent;
import shamu.media.render.RenderingConstantsI;
import shamu.media.render.Matrix4D;
import shamu.media.render.Matrix3D;
import shamu.media.render.Quaternion;
*/
public class GraphicsContextVisitor implements ContextVisitorI {

	public GraphicsContextVisitor() {}

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params) {}

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params) {
/*
      	RenderingFrame frame = (RenderingFrame)params[0];

		VertexReceptor view = new VertexReceptor(ImageIO.FORMAT_PIXEL_INTERLEAVED, 800, 800);
     	RenderNotifier notifier = new RenderNotifier();

		GraphicsAttributes attributes = (GraphicsAttributes)params[2];

		view.setProjectionType(VertexReceptor.PERSPECTIVE_PROJECTION);
		view.setNearPlane(attributes.nearPlane);
 		view.setFarPlane(attributes.farPlane);
  		view.setFieldOfView(attributes.fieldOfView);
 		view.setShutterSpeed(attributes.shutterSpeed);
      	view.updateProjectionMatrix();
      	view.setFocalLength(attributes.focalLength);
      	view.setFStop(attributes.fstop);

      	PointLight primaryLight = new PointLight();

      	primaryLight.setIncidentEnergyR(attributes.incidentEnergyR);
      	primaryLight.setIncidentEnergyG(attributes.incidentEnergyG);
      	primaryLight.setIncidentEnergyB(attributes.incidentEnergyB);

      	primaryLight.setSourceX(attributes.lightSourceX);
      	primaryLight.setSourceY(attributes.lightSourceY);
      	primaryLight.setSourceZ(attributes.lightSourceZ);

      	notifier.setLight(primaryLight, 0);
      	notifier.setSuperSamplingDimension(3);
      	notifier.addObserver(view);

		double[] omega = resolutionContext.getEquation().getOmega();

      	Plane vertexProcedure = new Plane(0, 0, 0, -(float)omega[1] / 2.0f, -(float)omega[2] / 2.0f, (float)omega[1] / 2.0f, (float)omega[2] / 2.0f);
      	VertexSystem vertexSystem = new VertexSystem(vertexProcedure, resolutionContext.getNSpatialCells() - 1, resolutionContext.getNSpatialCells() - 1);

      	buildVertexSystem(vertexSystem, resolutionContext, (double[])params[1]);
      	buildNormals(vertexSystem);

      	vertexSystem.setDiffuseCoefficientR(attributes.diffuseCoefficientR);
      	vertexSystem.setDiffuseCoefficientG(attributes.diffuseCoefficientG);
      	vertexSystem.setDiffuseCoefficientB(attributes.diffuseCoefficientB);

      	vertexSystem.setEmissiveCoefficientR(attributes.emissiveCoefficientR);
      	vertexSystem.setEmissiveCoefficientG(attributes.emissiveCoefficientG);
      	vertexSystem.setEmissiveCoefficientB(attributes.emissiveCoefficientB);

      	vertexSystem.setSpecularCoefficientR(attributes.specularCoefficientR);
      	vertexSystem.setSpecularCoefficientG(attributes.specularCoefficientG);
      	vertexSystem.setSpecularCoefficientB(attributes.specularCoefficientR);

	  	vertexSystem.setFresnelCoefficientR(attributes.fresnelCoefficientR);
      	vertexSystem.setFresnelCoefficientG(attributes.fresnelCoefficientG);
      	vertexSystem.setFresnelCoefficientB(attributes.fresnelCoefficientB);
      	vertexSystem.setMicrofacetRoughness(attributes.microfacetRoughness);

      	RenderingAttributes renderingAttributes = vertexSystem.getRenderingAttributes();
      	renderingAttributes.setLocalShadingAttribute(RenderingConstantsI.COOK_TORRANCE_SHADING_ENABLED);

      	SceneLocale locale = new SceneLocale();

		TransformBranch branch1 = new TransformBranch(new Matrix4D(Matrix3D.createEulerMatrix(attributes.yawl, attributes.pitch, attributes.roll), 0.0f, 0.0f, 0.0f));
		TransformBranch branch2 = new TransformBranch(new Matrix4D(new Quaternion(1.0f, 0.0f, 0.0f, 0.0f), attributes.translationX, attributes.translationY, attributes.translationZ));

 		branch2.addChild(branch1);
		branch1.addChild(vertexSystem);

      	locale.addBranch(branch2);

      	SceneGraphAgent agent = new SceneGraphAgent(notifier);
      	agent.addLocale(locale);

   //   frame.setSize(800, 800);
   //   frame.attachViewObject(view);
   //   frame.setVisible(true);

      	frame.attachViewObject(view);

	  	agent.wakeup();
      	agent.start();
      	agent.stop();

		frame.repaint();
*/
	}

/*	protected void buildVertexSystem(VertexSystem vertexSystem, ResolutionContext resolutionContext, double[] x_k) {

		double[] omega = resolutionContext.getEquation().getOmega();

		Mesh mesh = (Mesh)vertexSystem.getGeometry();

		for(int k = 0; k < x_k.length; k++) {

			double[] coordinates = resolutionContext.fetchCoordinates(k);

			float x = (float)coordinates[0] - (float)omega[1] / 2.0f;
			float z = (float)coordinates[1] - (float)omega[2] / 2.0f;

			mesh.setVertex(x , -(float)x_k[k] , z , 3 * k);

		}

	}
*/
/*	protected void buildNormals(VertexSystem vertexSystem) {
/
		Mesh mesh = (Mesh)vertexSystem.getGeometry();

		mesh.resetVertexNormals();

	}
*/
}