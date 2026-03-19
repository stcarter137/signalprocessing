package signalprocessing.partialdifferentialequations;

abstract public class PartialDifferentialEquationContext {

	protected PartialDifferentialEquation equation;

	protected PartialDifferentialEquationContext(PartialDifferentialEquation equation) { this.equation = equation; }

	abstract public void accept(ContextVisitorI visitor, double t, Object[] params);	

	public PartialDifferentialEquation getEquation() { return equation; }

	public void setEquation(PartialDifferentialEquation equation) { this.equation = equation; }

}