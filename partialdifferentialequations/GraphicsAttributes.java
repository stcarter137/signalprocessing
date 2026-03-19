package signalprocessing.partialdifferentialequations;

public class GraphicsAttributes {

	protected float nearPlane = 10.0f;

	protected float farPlane = 70.0f;

	protected float fieldOfView = (float)(Math.PI / 3.0);

	protected float shutterSpeed = .2f;

	protected float focalLength = 10.0f;

	protected float fstop = 120.0f;

	protected float incidentEnergyR = 8.0f;

	protected float incidentEnergyG = 8.0f;

	protected float incidentEnergyB = 8.0f;

	protected float lightSourceX = 0.0f;

	protected float lightSourceY = -10.0f;

	protected float lightSourceZ = -20.0f;

	protected float diffuseCoefficientR = .01f;

	protected float diffuseCoefficientG = .06f;

	protected float diffuseCoefficientB = .09f;

	protected float emissiveCoefficientR = 0.0f;

	protected float emissiveCoefficientG = 0.0f;

	protected float emissiveCoefficientB = 	0.0f;

	protected float specularCoefficientR = 0.912f;

	protected float specularCoefficientG = 0.962f;

	protected float specularCoefficientB = 0.999f;

	protected float fresnelCoefficientR = 0.2f;

	protected float fresnelCoefficientG = 0.4f;

	protected float fresnelCoefficientB = 0.8f;

	protected float microfacetRoughness = 3.8f;

	protected float translationX = 0.0f;

	protected float translationY = 10.0f;

	protected float translationZ = 30.0f;

	protected float yawl = (float)Math.PI / 16.0f;

	protected float pitch = (float)Math.PI / 6.0f;

	protected float roll = 0.0f;

	public GraphicsAttributes() {}

	protected void setNearPlane(float nearPlane){ this.nearPlane = nearPlane; }

	protected void setFarPlane(float farPlane){ this.farPlane = farPlane; }

	protected void setFieldOfView(float fieldOfView){ this.fieldOfView = fieldOfView; }

	protected void setShutterSpeed(float shutterSpeed){ this.shutterSpeed = shutterSpeed; }

	protected void setFocalLength(float focalLength){ this.focalLength = focalLength; }

	protected void setFStop(float fstop){ this.fstop = fstop; }

	protected void setIncidentEnergyR(float incidentEnergyR){ this.incidentEnergyR = incidentEnergyR; }

	protected void setIncidentEnergyG(float incidentEnergyG){ this.incidentEnergyG = incidentEnergyG; }

	protected void setIncidentEnergyB(float incidentEnergyB){ this.incidentEnergyB = incidentEnergyB; }

	protected void setLightSourceX(float lightSourceX){ this.lightSourceX = lightSourceX; }

	protected void setLightSourceY(float lightSourceY){ this.lightSourceY = lightSourceY; }

	protected void setLightSourceZ(float lightSourceZ){ this.lightSourceZ = lightSourceZ; }

	protected void setDiffuseCoefficientR(float diffuseCoefficientR){ this.diffuseCoefficientR = diffuseCoefficientR; }

	protected void setDiffuseCoefficientG(float diffuseCoefficientG){ this.diffuseCoefficientG = diffuseCoefficientG; }

	protected void setDiffuseCoefficientB(float diffuseCoefficientB){ this.diffuseCoefficientB = diffuseCoefficientB; }

	protected void setEmissiveCoefficientR(float emissiveCoefficientR){ this.emissiveCoefficientR = emissiveCoefficientR; }

	protected void setEmissiveCoefficientG(float emissiveCoefficientG){ this.emissiveCoefficientG = emissiveCoefficientG; }

	protected void setEmissiveCoefficientB(float emissiveCoefficientB){ this.emissiveCoefficientB = emissiveCoefficientB; }

	protected void setSpecularCoefficientR(float specularCoefficientR){ this.specularCoefficientR = specularCoefficientR; }

	protected void setSpecularCoefficientG(float specularCoefficientG){ this.specularCoefficientG = specularCoefficientG; }

	protected void setSpecularCoefficientB(float specularCoefficientB){ this.specularCoefficientB = specularCoefficientB; }

	protected void setFresnelCoefficientR(float fresnelCoefficientR){ this.fresnelCoefficientR = fresnelCoefficientR; }

	protected void setFresnelCoefficientG(float fresnelCoefficientG){ this.fresnelCoefficientG = fresnelCoefficientG; }

	protected void setFresnelCoefficientB(float fresnelCoefficientB) { this.fresnelCoefficientB = fresnelCoefficientB; }

	protected void setMicrofacetRoughness(float microfacetRoughness) { this.microfacetRoughness = microfacetRoughness; }

	protected void setTranslationX(float translationX) { this.translationX = translationX; }

	protected void setTranslationY(float translationY) { this.translationY = translationY; }

	protected void setTranslationZ(float translationZ) { this.translationZ = translationZ; }

	protected void setYawl(float yawl) { this.yawl = yawl; }

	protected void setPitch(float pitch) { this.pitch = pitch; }

	protected void setRoll(float roll) { this.roll = roll; }

	protected float getNearPlane(){ return this.nearPlane; }

	protected float getFarPlane(){ return this.farPlane; }

	protected float getFieldOfView(){ return this.fieldOfView; }

	protected float getShutterSpeed(){ return this.shutterSpeed; }

	protected float getFocalLength(){ return this.focalLength; }

	protected float getFStop(){ return this.fstop; }

	protected float getIncidentEnergyR(){ return this.incidentEnergyR; }

	protected float getIncidentEnergyG(){ return this.incidentEnergyG; }

	protected float getIncidentEnergyB(){ return this.incidentEnergyB; }

	protected float getLightSourceX(){ return this.lightSourceX; }

	protected float getLightSourceY(){ return this.lightSourceY; }

	protected float getLightSourceZ(){ return this.lightSourceZ; }

	protected float getDiffuseCoefficientR(){ return this.diffuseCoefficientR; }

	protected float getDiffuseCoefficientG(){ return this.diffuseCoefficientG; }

	protected float getDiffuseCoefficientB(){ return this.diffuseCoefficientB; }

	protected float getEmissiveCoefficientR(){ return this.emissiveCoefficientR; }

	protected float getEmissiveCoefficientG(){ return this.emissiveCoefficientG; }

	protected float getEmissiveCoefficientB(){ return this.emissiveCoefficientB; }

	protected float getSpecularCoefficientR(){ return this.specularCoefficientR; }

	protected float getSpecularCoefficientG(){ return this.specularCoefficientG; }

	protected float getSpecularCoefficientB(){ return this.specularCoefficientB; }

	protected float getFresnelCoefficientR(){ return this.fresnelCoefficientR; }

	protected float getFresnelCoefficientG(){ return this.fresnelCoefficientG; }

	protected float getFresnelCoefficientB(){ return this.fresnelCoefficientB; }

	protected float getMicrofacetRoughness() { return this.microfacetRoughness; }

	protected float getTranslationX() { return this.translationX; }

	protected float getTranslationY() { return this.translationY; }

	protected float getTranslationZ() { return this.translationZ; }

	protected float getYawl() { return this.yawl; }

	protected float getPitch() { return this.pitch; }

	protected float getRoll() { return this.roll ; }


}
