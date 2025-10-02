import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Class for managing room-related user interface
public class RoomManagementUI {
    // Method to display the room management screen
    private static void showRoomManagementScreen() {
        // Create the main frame for the room management application
        JFrame roomFrame = new JFrame("Room Management");
        roomFrame.setSize(600, 400); // Set frame size
        roomFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set default close operation
        roomFrame.setLocationRelativeTo(null); // Center the frame on the screen

        // Create a panel to hold the room management buttons (Add a Room and View a Room)
        JPanel roomPanel = new JPanel(new GridLayout(3, 1)); // Use GridLayout with 3 rows and 1 column
        JButton addRoomButton = new JButton("Add a Room"); // Button to add a new room
        JButton viewRoomButton = new JButton("View a Room"); // Button to view room details

        // Add action listeners to the buttons
        addRoomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call method to show the dialog for adding a room
                showAddRoomDialog(roomFrame);
            }
        });

        viewRoomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call method to show the dialog for viewing room details
                showViewRoomDialog(roomFrame);
            }
        });

        // Add buttons to the panel
        roomPanel.add(addRoomButton);
        roomPanel.add(viewRoomButton);

        // Add panel to the main frame
        roomFrame.add(roomPanel);
        roomFrame.setVisible(true); // Make the frame visible
    }

    // Method to display the dialog for adding a new room
    private static void showAddRoomDialog(JFrame parentFrame) {
        // Create a dialog to add a room, with a title and modal setting
        JDialog addRoomDialog = new JDialog(parentFrame, "Add a Room", true);
        addRoomDialog.setSize(400, 300); // Set dialog size
        addRoomDialog.setLayout(new GridLayout(7, 2)); // Use GridLayout with 7 rows and 2 columns

        // Create labels and text fields for entering room information
        JLabel roomIDLabel = new JLabel("Room ID:");
        JTextField roomIDField = new JTextField();
        JLabel roomNumberLabel = new JLabel("Room Number:");
        JTextField roomNumberField = new JTextField();
        JLabel floorLabel = new JLabel("Floor:");
        JTextField floorField = new JTextField();
        JLabel capacityLabel = new JLabel("Capacity:");
        JTextField capacityField = new JTextField();
        JLabel typeLabel = new JLabel("Type (Lab Room / Lecture Hall):");
        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Lab Room", "Lecture Hall"});
        JLabel extraLabel = new JLabel(); // Label for additional information based on room type
        JTextField extraField = new JTextField(); // Text field for entering additional information

        // Action listener for type combo box to update extra information label
        typeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (typeComboBox.getSelectedItem().equals("Lab Room")) {
                    extraLabel.setText("No. of PCs:");
                } else {
                    extraLabel.setText("Microphone Type:");
                }
            }
        });

        // Create button to confirm room addition
        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Validation, add room to system, close dialog
                addRoomDialog.dispose();
            }
        });

        // Add labels, fields, and button to the dialog
        addRoomDialog.add(roomIDLabel);
        addRoomDialog.add(roomIDField);
        addRoomDialog.add(roomNumberLabel);
        addRoomDialog.add(roomNumberField);
        addRoomDialog.add(floorLabel);
        addRoomDialog.add(floorField);
        addRoomDialog.add(capacityLabel);
        addRoomDialog.add(capacityField);
        addRoomDialog.add(typeLabel);
        addRoomDialog.add(typeComboBox);
        addRoomDialog.add(extraLabel);
        addRoomDialog.add(extraField);
        addRoomDialog.add(new JLabel());
        addRoomDialog.add(confirmButton);

        // Make the dialog visible
        addRoomDialog.setVisible(true);
    }

    // Method to display the dialog for viewing room details
    private static void showViewRoomDialog(JFrame parentFrame){}
}
