
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class WorkoutLogbook extends JFrame {

    // Input fields
    private JTextField exerciseField;
    private JTextField setsField;
    private JTextField repsField;
    private JTextField weightField;

    // Table
    private DefaultTableModel model;
    private JTable workoutTable;

    // Dashboard statistics
    private JLabel totalWorkouts;
    private JLabel totalExercises;
    private JLabel trainingDays;

    public WorkoutLogbook() {

        setTitle("Workout Logbook");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(15, 15));

        // Header
        add(createHeader(), BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        // Dashboard statistics
        mainPanel.add(createDashboard(), BorderLayout.NORTH);

        // Input form
        mainPanel.add(createInputPanel(), BorderLayout.WEST);

        // Workout history
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Header section
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("WORKOUT LOGBOOK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Track your training. Monitor your progress.");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        return header;
    }

    // Dashboard section
    private JPanel createDashboard() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 15, 0));
        panel.setBackground(new Color(245, 247, 250));

        totalWorkouts = new JLabel("0");
        totalExercises = new JLabel("0");
        trainingDays = new JLabel("0");

        panel.add(createCard("Total Workouts", totalWorkouts));
        panel.add(createCard("Unique Exercises", totalExercises));
        panel.add(createCard("Training Days", trainingDays));

        return panel;
    }

    // Individual dashboard card
    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.PLAIN, 14));
        heading.setForeground(Color.GRAY);

        value.setFont(new Font("Arial", Font.BOLD, 25));
        value.setForeground(new Color(30, 41, 59));

        card.add(heading);
        card.add(value);

        return card;
    }

    // Workout input section
    private JPanel createInputPanel() {

        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setPreferredSize(new Dimension(240, 0));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel heading = new JLabel("ADD WORKOUT");
        heading.setFont(new Font("Arial", Font.BOLD, 17));

        exerciseField = new JTextField();
        setsField = new JTextField();
        repsField = new JTextField();
        weightField = new JTextField();

        panel.add(heading);

        panel.add(new JLabel("Exercise Name"));
        panel.add(exerciseField);

        panel.add(new JLabel("Number of Sets"));
        panel.add(setsField);

        panel.add(new JLabel("Repetitions"));
        panel.add(repsField);

        panel.add(new JLabel("Weight (kg)"));
        panel.add(weightField);

        JButton addButton = new JButton("Add Workout");
        addButton.setBackground(new Color(37, 99, 235));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> addWorkout());

        JButton clearButton = new JButton("Clear Form");
        clearButton.addActionListener(e -> clearForm());

        panel.add(addButton);
        panel.add(clearButton);

        return panel;
    }

    // Workout history table
    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel heading = new JLabel("WORKOUT HISTORY");
        heading.setFont(new Font("Arial", Font.BOLD, 17));

        String[] columns = {
                "Date", "Exercise", "Sets", "Reps", "Weight (kg)"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        workoutTable = new JTable(model);
        workoutTable.setRowHeight(30);
        workoutTable.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(workoutTable);

        JButton deleteButton = new JButton("Delete Selected Workout");
        deleteButton.addActionListener(e -> deleteWorkout());

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(deleteButton, BorderLayout.SOUTH);

        return panel;
    }

    // Add workout functionality
    private void addWorkout() {

        try {

            String exercise = exerciseField.getText().trim();

            int sets = Integer.parseInt(setsField.getText().trim());
            int reps = Integer.parseInt(repsField.getText().trim());
            double weight = Double.parseDouble(weightField.getText().trim());

            if (exercise.isEmpty() || sets <= 0 ||
                    reps <= 0 || weight < 0 ||
                    Double.isInfinite(weight) ||
                    Double.isNaN(weight)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid workout details."
                );

                return;
            }

            Object[] row = {
                    LocalDate.now(),
                    exercise,
                    sets,
                    reps,
                    weight
            };

            model.addRow(row);

            updateDashboard();
            clearForm();

            JOptionPane.showMessageDialog(
                    this,
                    "Workout added successfully!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for sets, reps and weight."
            );
        }
    }

    // Clear input fields
    private void clearForm() {

        exerciseField.setText("");
        setsField.setText("");
        repsField.setText("");
        weightField.setText("");
    }

    // Delete selected workout
    private void deleteWorkout() {

        int selectedRow = workoutTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a workout to delete."
            );

            return;
        }

        int modelRow = workoutTable.convertRowIndexToModel(selectedRow);
        model.removeRow(modelRow);

        updateDashboard();
    }

    // Update dashboard statistics
    private void updateDashboard() {

        Set<String> exercises = new HashSet<>();
        Set<String> dates = new HashSet<>();

        for (int i = 0; i < model.getRowCount(); i++) {

            exercises.add(
                    model.getValueAt(i, 1).toString().toLowerCase()
            );

            dates.add(
                    model.getValueAt(i, 0).toString()
            );
        }

        totalWorkouts.setText(
                String.valueOf(model.getRowCount())
        );

        totalExercises.setText(
                String.valueOf(exercises.size())
        );

        trainingDays.setText(
                String.valueOf(dates.size())
        );
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new WorkoutLogbook();
        });
    }
}