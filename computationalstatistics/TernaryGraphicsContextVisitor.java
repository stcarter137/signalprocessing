package signalprocessing.computationalstatistics;
 
import shamu.media.render.VertexReceptor;
import shamu.media.render.VertexSystem;
import shamu.media.render.BezierTriangle;
import shamu.media.render.Mesh;
import shamu.media.render.SceneLocale;
import shamu.media.render.SceneGraphAgent; 
import shamu.media.render.RenderingConstantsI;
import shamu.utils.swing.RenderingFrame;
import java.util.stream.DoubleStream;
import java.util.Arrays;

public class TernaryGraphicsContextVisitor extends GraphicsContextVisitor {

	public TernaryGraphicsContextVisitor(GraphicsConfiguration configuration) { super(configuration); }

	public void visit(ContinuousMultivariateDistribution distribution) {

      	double[][] probabilityData = buildProbabilityData(distribution, 256);
     	VertexSystem vertexSystem  = buildVertexSystem(probabilityData, configuration.surfaceWidth);		

     	initializeShadingAttributes(vertexSystem);

		if(configuration.textureType == GraphicsConfiguration.GRID_TEXTURE)
			initializeGridTexture(vertexSystem);

     	SceneLocale locale = buildSceneGraphBranch(vertexSystem);

     	DoubleStream probabilityStream = buildDataStream(probabilityData);
     	VertexReceptor camera = buildCameraSystem(probabilityStream);
     	
     	SceneGraphAgent agent = buildSceneGraphAgent(camera, locale);
     	RenderingFrame frame = 	buildRenderingFrame(camera);

	  	agent.wakeup();
      	agent.start();
		agent.stop();

		frame.setVisible(true);

	}

	protected VertexSystem buildVertexSystem(double[][] probabilityData, double realWidth) {

		float h = (float)(Math.sqrt(3.0) * realWidth / 4.0);

      	float[][] controlpoints = new float[][] { {-(float)realWidth / 2, 0, -h / 2.0f, (float)realWidth / 2, 0, -h / 2.0f}, {0, 0, h / 2.0f } };
      	BezierTriangle triangle = new shamu.media.render.BezierTriangle(1, controlpoints);

		VertexSystem vertexSystem = new VertexSystem(triangle, 256, RenderingConstantsI.INDEXED_PALLETTE_SHADING);

		Mesh mesh = (Mesh)vertexSystem.getGeometry();

		int numVertices = mesh.getVertexArrayStop() / 3;

		for(int k = 0; k < numVertices; k++) {

			float[] vertex = new float[3];
			float[] texel = new float[2];

			mesh.getVertex(vertex, 3 * k);
			mesh.getTexel(texel, 2 * k);

			int j = (int)(texel[0] * (probabilityData.length - 1));
			int m = (int)(texel[1] * (probabilityData.length - 1));

			float x = vertex[0];
			float y = vertex[1] - (float)probabilityData[j][m];
			float z = vertex[2];

			mesh.setVertex(x , y , z , 3 * k);

		}

		mesh.resetVertexNormals();

		return vertexSystem; 

	}

	protected double[][] buildProbabilityData(ContinuousMultivariateDistribution distribution, int gridCellsWidthMax) {

		double[][] probabilityData = new double[gridCellsWidthMax][];

		for(int k = 0; k < probabilityData.length; k++)
			probabilityData[k] = new double[gridCellsWidthMax - k];

	  	for(int j = 0; j < probabilityData.length; j++) {
			for(int k = 0; k < probabilityData[j].length; k++) {

				double u = j / (double)probabilityData.length;
				double v = k / (double)probabilityData.length;

				probabilityData[j][k] = distribution.probabilityDensity(new double[] {u, v});

			}

	  	}

	  	double max = buildDataStream(probabilityData).max().getAsDouble();

	  	for(int j = 0; j < probabilityData.length; j++) 
			for(int k = 0; k < probabilityData[j].length; k++) 
      			probabilityData[j][k] = 37.0 * probabilityData[j][k] / max; 

	  	return probabilityData;

	}

	protected DoubleStream buildDataStream(double[][] probabilityData) {

		DoubleStream dataStream = Arrays.stream(probabilityData[0]);

		for(int k = 1; k < probabilityData.length; k++) 
			dataStream = DoubleStream.concat(dataStream, Arrays.stream(probabilityData[k]));

		return dataStream;


	}

}