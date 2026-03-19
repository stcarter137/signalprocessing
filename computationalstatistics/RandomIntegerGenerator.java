package signalprocessing.computationalstatistics;

import java.util.Random;

abstract public class RandomIntegerGenerator {

	protected Random uniformGenerator; 

	protected RandomIntegerGenerator(Random uniformGenerator) { this.uniformGenerator = uniformGenerator; }

	abstract public int nextRandomInteger();

	public Random getUniformGenerator() { return this.uniformGenerator; }

	public void setUniformGenerator(Random uniformGenerator) { this.uniformGenerator = uniformGenerator; }

}