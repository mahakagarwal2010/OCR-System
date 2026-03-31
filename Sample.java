package optical_character_recognition;

import java.util.Vector;

public class Sample {
    private Vector<Double> inputVector;
    private Vector<Double> outputVector;

    public Sample(Vector<Double> inputVector, Vector<Double> outputVector) {
        this.inputVector = inputVector;
        this.outputVector = outputVector;
    }

    public Vector<Double> getInputVector() {
        return inputVector;
    }

    public Vector<Double> getOutputVector() {
        return outputVector;
    }
}
