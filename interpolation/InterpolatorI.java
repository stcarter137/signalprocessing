package signalprocessing.interpolation;

public interface InterpolatorI  {

	abstract public double interpolate(double t, double[] t_k, double[] z_k, int n, int m, int key);

}