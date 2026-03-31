package optical_character_recognition;

import java.util.Vector;

public class Neuron {
    private String name;
    private double output;
    private double delta;
    private Vector<Synapse> incomingSynapses;

    public Neuron(String name) {
        this.name = name;
        this.incomingSynapses = new Vector<>();
    }

    public void activate() {
        // Calculate neuron output using a weighted sum
        double sum = 0.0;
        for (Synapse synapse : incomingSynapses) {
            sum += synapse.getWeight() * synapse.getInputNeuron().getOutput();
        }
        this.output = sigmoid(sum); // Apply sigmoid activation function
    }

    public void setDelta(double delta) {
        this.delta = delta;
    }

    public double getOutput() {
        return output;
}

    public void setOutput(double output) {
        this.output = output;
    }

    public double getDelta() {
        return delta;
    }

    public void addIncomingSynapse(Synapse synapse) {
        this.incomingSynapses.add(synapse);
    }

    public Vector<Synapse> getIncomingSynapses() {
        return incomingSynapses;
    }

    public Synapse getSynapseToNeuron(Neuron nextNeuron) {
        // Return the synapse to the next neuron
        for (Synapse synapse : incomingSynapses) {
            if (synapse.getOutputNeuron() == nextNeuron) {
                return synapse;
            }
        }
        return null;
    }

    private double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }
}
