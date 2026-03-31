package optical_character_recognition;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Main extends Frame implements ActionListener {
    private TextField inputField;
    private Label outputLabel;
    private Perceptron perceptron;

    public Main() {
        this.setSize(400, 300);
        this.setLayout(new FlowLayout());

        inputField = new TextField(20);
        Button trainButton = new Button("Train");
        Button recognizeButton = new Button("Recognize");
        outputLabel = new Label("Output:");

        trainButton.addActionListener(this);
        recognizeButton.addActionListener(this);

        this.add(inputField);
        this.add(trainButton);
        this.add(recognizeButton);
        this.add(outputLabel);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Train")) {
            Vector<Sample> trainingData = new Vector<>();

            // Corrected training data initialization
            trainingData.add(new Sample(new Vector<>(Arrays.asList(0.0, 0.0)), new Vector<>(Arrays.asList(0.0))));
            trainingData.add(new Sample(new Vector<>(Arrays.asList(0.0, 1.0)), new Vector<>(Arrays.asList(1.0))));
            trainingData.add(new Sample(new Vector<>(Arrays.asList(1.0, 0.0)), new Vector<>(Arrays.asList(1.0))));
            trainingData.add(new Sample(new Vector<>(Arrays.asList(1.0, 1.0)), new Vector<>(Arrays.asList(0.0))));

            // Create and train perceptron
            perceptron = new Perceptron(2, 2, 1, 0.1); // Example: 2 inputs, 2 hidden neurons, 1 output
            perceptron.train(trainingData, 10000); // Train for 10,000 epochs

            outputLabel.setText("Training complete.");
        }

        if (command.equals("Recognize")) {
            String input = inputField.getText();
            Vector<Double> inputVector = new Vector<>();

            // Convert the input string into a vector of doubles (0 or 1)
            for (char c : input.toCharArray()) {
                inputVector.add((double) (c - '0'));
            }

            // Recognize using the trained perceptron
            Vector<Double> outputVector = perceptron.recognize(inputVector);
            outputLabel.setText("Recognized Output: " + outputVector);
        }
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.setVisible(true);
    }
}
