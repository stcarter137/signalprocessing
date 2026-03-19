package signalprocessing.imaging.dataoperators;

import java.awt.geom.Rectangle2D;

public class BlockKernelEvaluator implements KernelEvaluatorI {

	protected double[] blockData;

	protected double blockWidth;

	protected double blockHeight;

	public BlockKernelEvaluator(double[] blockData, double blockWidth, double blockHeight) {

		this.blockData = blockData;

		this.blockWidth = blockWidth;
		this.blockHeight = blockHeight;

	}

	public double evaluate(double x, double y, double centerX, double centerY, int index) {

		double sample = 0.0;

		double x0 = centerX - blockWidth / 2.0;
		double y0 = centerY - blockHeight / 2.0;

		Rectangle2D blockArea = new Rectangle2D.Double(x0, y0, blockWidth, blockHeight);

		if(blockArea.contains(x, y)) {

			int j = (int)(x - x0);
			int k = (int)(y - y0);

			sample = blockData[(int)this.blockWidth * k + j];

		}

	 	return sample;

	}

}