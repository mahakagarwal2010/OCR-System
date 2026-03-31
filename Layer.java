package optical_character_recognition;

import java.util.Vector;

public class Layer {
    private Vector<Neuron> neurons;
    private String name;

    public Layer(int size, String name) {
        this.neurons = new Vector<>();
        this.name = name;

        // Initialize neurons in the layer
        for (int i = 0; i < size; i++) {
            neurons.add(new Neuron(name + " Neuron " + i));
        }
    }
public Vector<Double> getOutput() {
        Vector<Double> output = new Vector<>();
        for (Neuron neuron : neurons) {
            output.add(neuron.getOutput());  // Assuming Neuron has 'getOutput' method
        }
        return output;
    }

    public Neuron getNeuron(int index) {
        return neurons.get(index);
    }

    public int size() {
        return neurons.size();
    }

    public Vector<Neuron> getNeurons() {
        return neurons;
    }
}
