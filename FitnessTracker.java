package in.Vanshcoding.FitnessTracker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FitnessTracker extends JFrame {

    private JTextField stepsField, distanceField;
    private JTextField heightField, weightField, goalField;
    private JButton trackButton;
    private JLabel resultLabel;

    public FitnessTracker() {

        setTitle("Health and Fitness Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 350);
        setLayout(new BorderLayout());

        stepsField = new JTextField(10);
        distanceField = new JTextField(10);
        heightField = new JTextField(10);
        weightField = new JTextField(10);
        goalField = new JTextField(10);

        trackButton = new JButton("Track Activity");
        resultLabel = new JLabel(" ", JLabel.CENTER);

        trackButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int steps = Integer.parseInt(stepsField.getText());
                    double distance = Double.parseDouble(distanceField.getText());
                    double height = Double.parseDouble(heightField.getText());
                    double weight = Double.parseDouble(weightField.getText());
                    int dailyGoal = Integer.parseInt(goalField.getText());

                    double calories = calculateCaloriesBurned(steps, distance);
                    double bmi = calculateBMI(height, weight);

                    String goalStatus = (steps >= dailyGoal)
                            ? "Daily Goal Achieved 🎉"
                            : "Daily Goal Not Achieved ❌";

                    resultLabel.setText(
                            "<html>"
                                    + "Calories Burned: " + String.format("%.2f", calories)
                                    + "<br>BMI: " + String.format("%.2f", bmi)
                                    + "<br>" + goalStatus
                                    + "</html>");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            FitnessTracker.this,
                            "Please enter valid numeric values in all fields!",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));

        inputPanel.add(new JLabel("Steps Taken:"));
        inputPanel.add(stepsField);

        inputPanel.add(new JLabel("Distance (km):"));
        inputPanel.add(distanceField);

        inputPanel.add(new JLabel("Height (cm):"));
        inputPanel.add(heightField);

        inputPanel.add(new JLabel("Weight (kg):"));
        inputPanel.add(weightField);

        inputPanel.add(new JLabel("Daily Steps Goal:"));
        inputPanel.add(goalField);

        inputPanel.add(new JLabel(""));
        inputPanel.add(trackButton);

        JPanel resultPanel = new JPanel();
        resultPanel.add(resultLabel);

        add(inputPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);
    }

    private double calculateCaloriesBurned(int steps, double distance) {
        double caloriesPerStep = 0.04;
        double caloriesPerKm = 60;
        return (steps * caloriesPerStep) + (distance * caloriesPerKm);
    }

    private double calculateBMI(double heightCm, double weight) {
        double heightMeter = heightCm / 100;
        return weight / (heightMeter * heightMeter);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FitnessTracker().setVisible(true);
        });
    }
}
