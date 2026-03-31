package optical_character_recognition;

public class Synapse {
    private Neuron inputNeuron;
    private Neuron outputNeuron;
    private double weight;

    public Synapse(Neuron inputNeuron, Neuron outputNeuron) {
        this.inputNeuron = inputNeuron;
        this.outputNeuron = outputNeuron;
        this.weight = Math.random(); // Initialize with random weight
    }

    public double getWeight() {
        return weight;
    }

    public void updateWeight(double delta) {
        this.weight += delta;
    }

    public Neuron getInputNeuron() {
        return inputNeuron;
    }

    public Neuron getOutputNeuron() {
        return outputNeuron;
    }
}
