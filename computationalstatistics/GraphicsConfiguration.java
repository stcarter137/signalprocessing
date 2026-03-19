package signalprocessing.computationalstatistics;

import shamu.media.render.Quaternion;

public class GraphicsConfiguration {

	public static final int GRID_TEXTURE = 0xABCDEF;

	protected int projectionType = shamu.media.render.VertexReceptor.PERSPECTIVE_PROJECTION;

	protected int textureType = GraphicsConfiguration.GRID_TEXTURE;

	protected float surfaceWidth = 124.0f;
	protected float surfaceHeight = 124.0f;

	protected float nearPlane = 20.0f;
	protected float farPlane = 170.0f;

	protected float fieldOfView = (float)(Math.PI / 3.0);

	protected float shutterSpeed = .2f;
	protected float focalLength = 10.0f;
	protected float fstop = 30.0f;

	protected float translateX = 0.0f;
	protected float translateY =  20.0f;
	protected float translateZ = 125.0f;

	protected float incidentEnergyR = 6.0f;
	protected float incidentEnergyG = 6.0f;
	protected float incidentEnergyB = 6.0f;

	protected float lightSourcePositionX = 0.0f; 
	protected float lightSourcePositionY = -65.0f; 
	protected float lightSourcePositionZ = -20.0f; 

	protected float diffuseCoefficentR = 0.0f;
	protected float diffuseCoefficentG = 0.06f;
	protected float diffuseCoefficentB = 0.09f;		

	protected float emissiveCoefficentR = 0.0f;
	protected float emissiveCoefficentG = 0.0f;
	protected float emissiveCoefficentB = 0.0f;	

	protected float specularCoefficentR = 0.0f;
	protected float specularCoefficentG = 0.926f;
	protected float specularCoefficentB = 0.999f;	

	protected float fresnelCoefficentR = 0.0f;
	protected float fresnelCoefficentG = 0.1f;
	protected float fresnelCoefficentB = 0.8f;

	protected float microfacetRoughness = 2.60f;

	protected Quaternion[] rotationSequence;

	protected int superSamplingDim = 3;

	public GraphicsConfiguration() {

		this.rotationSequence = new Quaternion[3];

		this.rotationSequence[0] = new Quaternion(1.0f, 0.0f, 0.0f, (float)Math.PI / 4);
		this.rotationSequence[1] = new Quaternion(0.0f, 1.0f, 0.0f, (float)Math.PI / 3);
		this.rotationSequence[2] = new Quaternion(0.0f, 1.0f, 0.0f, 0);//(float)Math.PI / 2);

	}

	public int getProjectionType() { return this.projectionType; }

	public int getTextureType() { return this.textureType; }

	public float getSurfaceWidth() { return this.surfaceWidth; }

	public float getSurfaceHeight() { return this.surfaceHeight; }

	public float getNearPlane() { return this.nearPlane; }

	public float getFarPlane() { return this.farPlane; }

	public float getFieldOfView() { return this.fieldOfView; }	

	public float getShutterSpeed() { return this.shutterSpeed; }

	public float getFocalLength() { return this.focalLength; }

	public float getFStop() { return this.fstop; }

	public float getTranslateX() { return this.translateX; }

	public float getTranslateY() { return this.translateY; }

	public float getTranslateZ() { return this.translateZ; }

	public Quaternion[] getRotationSequence() { return this.rotationSequence; }

	public int getSuperSamplingDim() { return this.superSamplingDim; }

	public void setProjectionType(int projectionType) { this.projectionType = projectionType; }

	public void setTextureType(int textureType) { this.textureType = textureType; }

	public void setSurfaceWidth(float surfaceWidth) { this.surfaceWidth = surfaceWidth; }

	public void setSurfaceHeight(float surfaceHeight) { this.surfaceHeight = surfaceHeight;}

	public void setNearPlane(float nearPlane) { this.nearPlane = nearPlane; }

	public void setFarPlane(float farPlane) { this.farPlane = farPlane; }

	public void setFieldOfView(float fieldOfView) { this.fieldOfView= fieldOfView; }

	public void setShutterSpeed(float shutterSpeed) { this.shutterSpeed = shutterSpeed; }

	public void setFocalLength(float focalLength) { this.focalLength = focalLength; }

	public void setFStop(float fstop) { this.fstop = fstop; }

	public void setTranslateX(float translateX) { this.translateX = translateX; }

	public void setTranslateY(float translateY) { this.translateY = translateY; }

	public void setTranslateZ(float translateZ) { this.translateZ = translateZ; }

	public void setRotationSequence(Quaternion[] rotationSequence) { this.rotationSequence = rotationSequence; }

	public void setSuperSamplingDim(int superSamplingDim) { this.superSamplingDim = superSamplingDim; }

} 