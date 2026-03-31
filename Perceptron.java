package optical_character_recognition;

import java.util.Vector;

public class Perceptron {
    private Vector<Layer> layers;
    private double learningRate;

    public Perceptron(int inputSize, int hiddenLayerSize, int outputSize, double learningRate) {
        this.layers = new Vector<>();
        this.learningRate = learningRate;

        // Initialize layers
        layers.add(new Layer(inputSize, "Input Layer"));
        layers.add(new Layer(hiddenLayerSize, "Hidden Layer"));
        layers.add(new Layer(outputSize, "Output Layer"));
    }

    public void train(Vector<Sample> trainingData, int epochs) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            double totalError = 0.0;
            for (Sample sample : trainingData) {
                // Perform forward pass
                forwardPass(sample.getInputVector());

                // Compute error and perform backward pass
                backwardPass(sample.getOutputVector(), sample.getInputVector());

                // Calculate the error for the current sample
                totalError += calculateSampleError(sample);
            }
            System.out.println("Epoch " + (epoch + 1) + " complete with error: " + totalError);
        }
    }

    private void forwardPass(Vector<Double> inputVector) {
        // Set the input layer's neurons' output
        Layer inputLayer = layers.get(0);
        for (int i = 0; i < inputVector.size(); i++) {
            inputLayer.getNeuron(i).setOutput(inputVector.get(i));
        }

        // Perform forward pass for hidden and output layers
        for (int layerIndex = 1; layerIndex < layers.size(); layerIndex++) {
            Layer currentLayer = layers.get(layerIndex);
            for (int i = 0; i < currentLayer.size(); i++) {
                currentLayer.getNeuron(i).activate();
            }
        }
    }

    private void backwardPass(Vector<Double> expectedOutput, Vector<Double> inputVector) {
        // Perform backward pass for the output layer
        Layer outputLayer = layers.get(layers.size() - 1);
        for (int i = 0; i < outputLayer.size(); i++) {
            Neuron neuron = outputLayer.getNeuron(i);
            double error = expectedOutput.get(i) - neuron.getOutput();
            neuron.setDelta(error * sigmoidDerivative(neuron.getOutput()));
        }

        // Perform backward pass for the hidden layers
        for (int layerIndex = layers.size() - 2; layerIndex >= 0; layerIndex--) {
            Layer currentLayer = layers.get(layerIndex);
            for (int i = 0; i < currentLayer.size(); i++) {
                Neuron neuron = currentLayer.getNeuron(i);
                double sum = 0.0;
                for (Neuron nextNeuron : layers.get(layerIndex + 1).getNeurons()) {
                    sum += nextNeuron.getDelta() * neuron.getSynapseToNeuron(nextNeuron).getWeight();
                }
                neuron.setDelta(sum * sigmoidDerivative(neuron.getOutput()));
            }
        }

        // Update weights
        for (Layer layer : layers) {
            for (Neuron neuron : layer.getNeurons()) {
                for (Synapse synapse : neuron.getIncomingSynapses()) {
                    synapse.updateWeight(neuron.getDelta() * learningRate);
                }
            }
        }
    }

    private double calculateSampleError(Sample sample) {
        // Calculate the error for a single sample
        double error = 0.0;
        Vector<Double> output = sample.getOutputVector();
        Vector<Double> predicted = getPredictedOutput(sample.getInputVector());

        for (int i = 0; i < output.size(); i++) {
            double diff = output.get(i) - predicted.get(i);
            error += Math.pow(diff, 2);
        }
        return error;
    }

    public Vector<Double> recognize(Vector<Double> inputVector) {
        forwardPass(inputVector);  // Assuming forwardPass method is implemented in the Perceptron
        Layer outputLayer = layers.get(layers.size() - 1); // Access the last layer as the output layer
        Vector<Double> output = new Vector<>();
        for (Neuron neuron : outputLayer.getNeurons()) {
            output.add(neuron.getOutput());
        }
        return output;  // Return the output of the output layer
    }

    private Vector<Double> getPredictedOutput(Vector<Double> inputVector) {
        // Get predicted output after performing forward pass
        forwardPass(inputVector);
        Layer outputLayer = layers.get(layers.size() - 1);
        Vector<Double> predictedOutput = new Vector<>();
        for (Neuron neuron : outputLayer.getNeurons()) {
            predictedOutput.add(neuron.getOutput());
        }
        return predictedOutput;
    }

    private double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    private double sigmoidDerivative(double x) {
        return x * (1 - x);  // Derivative of sigmoid function
    }
}
