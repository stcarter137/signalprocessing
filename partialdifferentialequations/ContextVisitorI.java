package signalprocessing.partialdifferentialequations;

public interface ContextVisitorI {

	public void visit(CartesianResolutionContext resolutionContext, double t, Object[] params);

	public void visit(Polar2DResolutionContext resolutionContext, double t, Object[] params);

}
