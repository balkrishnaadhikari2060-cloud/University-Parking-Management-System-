
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.io.*;

public class ParkingManagementSystem {
    static final Color MAROON = new Color(128, 0, 32);
    static final Color GOLD = new Color(212, 175, 55);
    static final Color GREEN = new Color(34, 139, 34);
    static final Color RED = new Color(200, 40, 40);
    // Total parking capacity for our demonstration
    static final int TOTAL_SPACES = 50;
    static final String FILE_NAME = "parking_records.txt";
    // Stores registered student vehicles and assigned spaces
    static Map<String, Integer> parkedVehicles = new HashMap<>();

    // Dashboard counters
    static JLabel availableLabel;
    static JLabel occupiedLabel;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                    "HT University Parking Management System");

            frame.setSize(950, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Main dashboard
            JPanel dashboard = new JPanel(
                    new BorderLayout(20, 20));

            dashboard.setBackground(new Color(240, 244, 248));

            dashboard.setBorder(
                    BorderFactory.createEmptyBorder(30, 30, 30, 30));

            // University heading
            JLabel heading = new JLabel(
                    "HUSTON-TILLOTSON UNIVERSITY PARKING",
                    SwingConstants.CENTER);

            heading.setFont(
                    new Font("Arial", Font.BOLD, 26));

            heading.setForeground(MAROON);

            // Parking statistics
            JPanel stats = new JPanel(
                    new GridLayout(1, 3, 20, 20));

            availableLabel = new JLabel(
                    "50", SwingConstants.CENTER);

            occupiedLabel = new JLabel(
                    "0", SwingConstants.CENTER);

            stats.add(createCard("TOTAL SPACES", "50"));
            stats.add(createCard("AVAILABLE", availableLabel));
            stats.add(createCard("OCCUPIED", occupiedLabel));

            // Dashboard buttons
            JPanel buttons = new JPanel(
                    new GridLayout(3, 2, 20, 20));

            JButton studentButton = new JButton("Student Parking");
            studentButton.setBackground(MAROON);
            studentButton.setForeground(Color.WHITE);
            studentButton.setFont(new Font("Arial", Font.BOLD, 16));
            studentButton.setFocusPainted(false);
            studentButton.setPreferredSize(new Dimension(250, 50));
            studentButton.setOpaque(true);
            studentButton.setBorderPainted(false);
            JButton facultyButton = new JButton("Faculty / Staff Parking");
            facultyButton.setBackground(MAROON);
            facultyButton.setForeground(Color.WHITE);
            facultyButton.setFont(new Font("Arial", Font.BOLD, 16));
            facultyButton.setFocusPainted(false);
            facultyButton.setPreferredSize(new Dimension(250, 50));
            facultyButton.setOpaque(true);
            facultyButton.setBorderPainted(false);
            JButton visitorButton = new JButton("Visitor Parking");
            visitorButton.setBackground(MAROON);
            visitorButton.setForeground(Color.WHITE);
            visitorButton.setFont(new Font("Arial", Font.BOLD, 16));
            visitorButton.setFocusPainted(false);
            visitorButton.setPreferredSize(new Dimension(250, 50));
            visitorButton.setOpaque(true);
            visitorButton.setBorderPainted(false);
            JButton recordsButton = new JButton("View Parking Records");
            recordsButton.setBackground(GOLD);
            recordsButton.setForeground(Color.BLACK);
            recordsButton.setFont(new Font("Arial", Font.BOLD, 16));
            recordsButton.setFocusPainted(false);
            recordsButton.setPreferredSize(new Dimension(250, 50));
            recordsButton.setOpaque(true);
            recordsButton.setBorderPainted(false);
            JButton exitButton = new JButton("Vehicle Exit");
            exitButton.setBackground(RED);
            exitButton.setForeground(Color.WHITE);
            exitButton.setFont(new Font("Arial", Font.BOLD, 16));
            exitButton.setFocusPainted(false);
            exitButton.setPreferredSize(new Dimension(250, 50));
            exitButton.setOpaque(true);
            exitButton.setBorderPainted(false);
            JButton mapButton = new JButton("View Parking Map");
            mapButton.setBackground(GOLD);
            mapButton.setForeground(Color.BLACK);
            mapButton.setFont(new Font("Arial", Font.BOLD, 16));
            mapButton.setFocusPainted(false);
            mapButton.setPreferredSize(new Dimension(250, 50));
            mapButton.setOpaque(true);
            mapButton.setBorderPainted(false);
            // Student registration button functionality
            studentButton.addActionListener(e -> {

                JTextField nameField = new JTextField();
                JTextField idField = new JTextField();
                JTextField plateField = new JTextField();

                Object[] fields = {
                        "Student Name:", nameField,
                        "Student ID:", idField,
                        "License Plate:", plateField
                };

                int result = JOptionPane.showConfirmDialog(
                        frame,
                        fields,
                        "Student Parking Registration",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE);

                if (result != JOptionPane.OK_OPTION) {
                    return;
                }

                String name = nameField.getText().trim();
                String id = idField.getText().trim();
                String plate = plateField.getText()
                        .trim().toUpperCase();

                // Validate registration
                if (name.isEmpty() ||
                        id.isEmpty() ||
                        plate.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Please complete all fields.");
                    return;
                }

                // Prevent duplicate parking
                if (parkedVehicles.containsKey(plate)) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "This vehicle is already parked!");
                    return;
                }

                // Check available parking
                if (parkedVehicles.size() >= TOTAL_SPACES) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Sorry! Parking lot is full.");
                    return;
                }

                // Find an available space
                int assignedSpace = findAvailableSpace();

                // Register vehicle
                parkedVehicles.put(plate, assignedSpace);
                saveParkingRecords();
                // Update dashboard
                updateDashboard();

                // Confirmation
                JOptionPane.showMessageDialog(
                        frame,
                        "STUDENT PARKING SUCCESSFUL!\n\n" +
                                "Student Name: " + name + "\n" +
                                "Student ID: " + id + "\n" +
                                "License Plate: " + plate + "\n" +
                                "Assigned Parking Space: " + assignedSpace);
            });
            // Faculty/Staff registration functionality
            facultyButton.addActionListener(e -> {

                JTextField nameField = new JTextField();
                JTextField idField = new JTextField();
                JTextField plateField = new JTextField();

                Object[] fields = {
                        "Faculty/Staff Name:", nameField,
                        "Employee ID:", idField,
                        "License Plate:", plateField
                };

                int result = JOptionPane.showConfirmDialog(
                        frame,
                        fields,
                        "Faculty / Staff Parking",
                        JOptionPane.OK_CANCEL_OPTION);

                if (result != JOptionPane.OK_OPTION) {
                    return;
                }

                String name = nameField.getText().trim();
                String id = idField.getText().trim();
                String plate = plateField.getText().trim().toUpperCase();

                if (name.isEmpty() || id.isEmpty() || plate.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            frame, "Please complete all fields.");
                    return;
                }

                if (parkedVehicles.containsKey(plate)) {
                    JOptionPane.showMessageDialog(
                            frame, "This vehicle is already parked!");
                    return;
                }

                if (parkedVehicles.size() >= TOTAL_SPACES) {
                    JOptionPane.showMessageDialog(
                            frame, "Sorry! Parking lot is full.");
                    return;
                }

                int assignedSpace = findAvailableSpace();

                parkedVehicles.put(plate, assignedSpace);
                saveParkingRecords();
                updateDashboard();

                JOptionPane.showMessageDialog(
                        frame,
                        "FACULTY/STAFF PARKING SUCCESSFUL!\n\n" +
                                "Name: " + name + "\n" +
                                "Employee ID: " + id + "\n" +
                                "License Plate: " + plate + "\n" +
                                "Assigned Parking Space: " + assignedSpace);
            });
            // Visitor registration functionality
            visitorButton.addActionListener(e -> {

                JTextField nameField = new JTextField();
                JTextField purposeField = new JTextField();
                JTextField plateField = new JTextField();

                Object[] fields = {
                        "Visitor Name:", nameField,
                        "Purpose of Visit:", purposeField,
                        "License Plate:", plateField
                };

                int result = JOptionPane.showConfirmDialog(
                        frame,
                        fields,
                        "Visitor Parking",
                        JOptionPane.OK_CANCEL_OPTION);

                if (result != JOptionPane.OK_OPTION) {
                    return;
                }

                String name = nameField.getText().trim();
                String purpose = purposeField.getText().trim();
                String plate = plateField.getText().trim().toUpperCase();

                if (name.isEmpty() || purpose.isEmpty() || plate.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            frame, "Please complete all fields.");
                    return;
                }

                if (parkedVehicles.containsKey(plate)) {
                    JOptionPane.showMessageDialog(
                            frame, "This vehicle is already parked!");
                    return;
                }

                if (parkedVehicles.size() >= TOTAL_SPACES) {
                    JOptionPane.showMessageDialog(
                            frame, "Sorry! Parking lot is full.");
                    return;
                }

                int assignedSpace = findAvailableSpace();

                parkedVehicles.put(plate, assignedSpace);
                saveParkingRecords();
                updateDashboard();

                JOptionPane.showMessageDialog(
                        frame,
                        "VISITOR PARKING SUCCESSFUL!\n\n" +
                                "Visitor Name: " + name + "\n" +
                                "Purpose of Visit: " + purpose + "\n" +
                                "License Plate: " + plate + "\n" +
                                "Assigned Parking Space: " + assignedSpace);
            });
            // View parking records functionality
            recordsButton.addActionListener(e -> {

                if (parkedVehicles.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            frame, "No vehicles are currently parked.");
                    return;
                }

                StringBuilder records = new StringBuilder();

                records.append("CURRENT PARKING RECORDS\n\n");

                for (Map.Entry<String, Integer> entry : parkedVehicles.entrySet()) {

                    records.append("License Plate: ")
                            .append(entry.getKey())
                            .append("\nParking Space: ")
                            .append(entry.getValue())
                            .append("\n------------------------\n");
                }

                records.append("\nTotal Parked Vehicles: ")
                        .append(parkedVehicles.size());

                JTextArea textArea = new JTextArea(
                        records.toString(), 15, 30);

                textArea.setEditable(false);

                JScrollPane scrollPane = new JScrollPane(textArea);

                JOptionPane.showMessageDialog(
                        frame,
                        scrollPane,
                        "Parking Records",
                        JOptionPane.INFORMATION_MESSAGE);
            });
            // Vehicle Exit functionality
            exitButton.addActionListener(e -> {

                String plate = JOptionPane.showInputDialog(
                        frame, "Enter vehicle license plate:");

                if (plate == null) {
                    return;
                }

                plate = plate.trim().toUpperCase();

                if (!parkedVehicles.containsKey(plate)) {
                    JOptionPane.showMessageDialog(
                            frame, "Vehicle not found!");
                    return;
                }

                int releasedSpace = parkedVehicles.remove(plate);
                saveParkingRecords();
                updateDashboard();

                JOptionPane.showMessageDialog(
                        frame,
                        "VEHICLE EXIT SUCCESSFUL!\n\n" +
                                "License Plate: " + plate + "\n" +
                                "Released Parking Space: " + releasedSpace);
            });
            mapButton.addActionListener(e -> {
                JPanel parkingMap = new JPanel(
                        new GridLayout(5, 10, 5, 5));

                for (int i = 1; i <= TOTAL_SPACES; i++) {
                    JLabel space = new JLabel(
                            "P" + i, SwingConstants.CENTER);

                    space.setOpaque(true);
                    space.setPreferredSize(new Dimension(60, 50));

                    if (parkedVehicles.containsValue(i)) {
                        space.setBackground(RED);
                    } else {
                        space.setBackground(GREEN);
                    }

                    space.setForeground(Color.WHITE);
                    parkingMap.add(space);
                }

                JOptionPane.showMessageDialog(
                        frame,
                        parkingMap,
                        "University Parking Map",
                        JOptionPane.PLAIN_MESSAGE);
            });
            // Add buttons to dashboard
            buttons.add(studentButton);
            buttons.add(facultyButton);
            buttons.add(visitorButton);
            buttons.add(recordsButton);
            buttons.add(exitButton);
            buttons.add(mapButton);
            dashboard.add(heading, BorderLayout.NORTH);
            dashboard.add(stats, BorderLayout.CENTER);
            dashboard.add(buttons, BorderLayout.SOUTH);

            frame.add(dashboard);
            loadParkingRecords();
            updateDashboard();
            frame.setVisible(true);
        });
    }

    // Save parking records to file
    public static void saveParkingRecords() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Map.Entry<String, Integer> entry : parkedVehicles.entrySet()) {

                writer.write(entry.getKey() + "\t" + entry.getValue());
                writer.newLine();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null, "Error saving parking records.");
        }
    }

    // Load parking records from file
    public static void loadParkingRecords() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\t");

                if (data.length == 2) {
                    int space = Integer.parseInt(data[1]);

                    if (space >= 1 && space <= TOTAL_SPACES
                            && !parkedVehicles.containsValue(space)
                            && !parkedVehicles.containsKey(data[0])) {

                        parkedVehicles.put(data[0], space);
                    }
                }
            }

        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null, "Error loading parking records.");
        }
    }

    // Finds the first available parking space
    public static int findAvailableSpace() {

        for (int space = 1; space <= TOTAL_SPACES; space++) {

            if (!parkedVehicles.containsValue(space)) {
                return space;
            }
        }

        return -1;
    }

    // Updates live parking statistics
    public static void updateDashboard() {

        int occupied = parkedVehicles.size();
        int available = TOTAL_SPACES - occupied;

        occupiedLabel.setText(String.valueOf(occupied));
        availableLabel.setText(String.valueOf(available));
    }

    // Creates a dashboard statistics card
    public static JPanel createCard(
            String title, String value) {

        JLabel valueLabel = new JLabel(
                value, SwingConstants.CENTER);

        return createCard(title, valueLabel);
    }

    public static JPanel createCard(
            String title, JLabel valueLabel) {

        JPanel card = new JPanel(
                new GridLayout(2, 1));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(200, 210, 220), 2));

        JLabel titleLabel = new JLabel(
                title, SwingConstants.CENTER);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 18));

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 42));

        if (title.equalsIgnoreCase("AVAILABLE")) {
            valueLabel.setForeground(GREEN);
        } else if (title.equalsIgnoreCase("OCCUPIED")) {
            valueLabel.setForeground(RED);
        } else {
            valueLabel.setForeground(MAROON);
        }

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }
}