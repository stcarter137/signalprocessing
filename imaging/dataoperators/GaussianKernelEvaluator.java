package signalprocessing.imaging.dataoperators;

public class GaussianKernelEvaluator implements KernelEvaluatorI {

	protected double variance = 32.0;

	public GaussianKernelEvaluator() {}

	public GaussianKernelEvaluator(double variance) { this.variance = variance; }

	public double evaluate(double x, double y, double offsetX, double offsetY, int index) {

		double magnitude = Math.pow(x - offsetX , 2) + Math.pow(y - offsetY, 2);

		double normalize = (1.0 / (2.0 * Math.PI * variance));

		return  normalize * Math.exp(-magnitude / (2 * variance));

	}

	public double getVariance() { return this.variance; }

	public void setVariance(double variance) { this.variance = variance; }

}
