package signalprocessing.imaging.dataoperators;

public interface KernelEvaluatorI {

	abstract public double evaluate(double x, double y, double centerX, double centerY, int index);

}