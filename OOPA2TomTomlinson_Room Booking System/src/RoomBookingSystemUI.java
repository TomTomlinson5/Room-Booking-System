// Room Booking System
// Author - Thomas Tomlinson - 18/04/2024

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class RoomBookingSystemUI {
    // Create a list to store room information
    private static ArrayList<String> roomInfoList = new ArrayList<>();

    public static void main(String[] args) {
        try {
            // Set the Windows look and feel
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start the application by showing the splash screen
        SwingUtilities.invokeLater(RoomBookingSystemUI::showSplashScreen);
    }

    // Method to display the splash screen
    private static void showSplashScreen() {
        JFrame splashFrame = new JFrame("Room Booking System");
        splashFrame.setSize(900, 600);
        splashFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        splashFrame.setLocationRelativeTo(null);

        // Adding image to the splash screen
        ImageIcon icon = new ImageIcon("src/Room-Booking-System.png");
        JLabel imageLabel = new JLabel(icon);
        splashFrame.add(imageLabel, BorderLayout.CENTER);

        // Splash screen text
        JLabel splashLabel = new JLabel("Book your room now! - Program by Tom Tomlinson");
        splashLabel.setHorizontalAlignment(JLabel.CENTER);
        splashLabel.setFont(new Font("Arial", Font.BOLD, 24));
        splashFrame.add(splashLabel, BorderLayout.SOUTH);

        splashFrame.setVisible(true);

        // Close splash screen after 10 seconds
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                splashFrame.dispose();
                showMenuScreen();
            }
        }, 10000);
    }

    // Method to display the main menu screen
    private static void showMenuScreen() {
        JFrame menuFrame = new JFrame("Room Booking System");
        menuFrame.setSize(600, 400);
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuFrame.setLocationRelativeTo(null);

        // Main menu panel
        JPanel menuPanel = new JPanel(new GridLayout(4, 1));
        JButton roomButton = new JButton("Room");
        JButton bookingButton = new JButton("Booking");
        JButton helpButton = new JButton("Help");
        JButton exitButton = new JButton("Exit");

        // Add action listeners for menu options
        roomButton.addActionListener(e -> {
            // Action for room button
            showRoomManagementScreen();
        });

        bookingButton.addActionListener(e -> {
            // Action for booking button
            showBookingManagementScreen();
        });

        helpButton.addActionListener(e -> {
            // Action for help button
            showHelpMessage(menuFrame);
        });

        exitButton.addActionListener(e -> {
            // Action for exit button
            int confirmed = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to exit the Room Booking System?", "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);

            if (confirmed == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Add menu components to the panel
        menuPanel.add(roomButton);
        menuPanel.add(bookingButton);
        menuPanel.add(helpButton);
        menuPanel.add(exitButton);

        // Add menu panel to frame
        menuFrame.add(menuPanel);
        menuFrame.setVisible(true);
    }

    // Method to display the room management screen
    private static void showRoomManagementScreen() {
        JFrame roomFrame = new JFrame("Room Management");
        roomFrame.setSize(600, 400);
        roomFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Disposes only this frame
        roomFrame.setLocationRelativeTo(null);

        JPanel roomPanel = new JPanel(new GridLayout(3, 1));
        JButton addRoomButton = new JButton("Add a Room");
        JButton viewRoomButton = new JButton("View a Room");

        // Add action listeners for room management options
        addRoomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddRoomDialog(roomFrame);
            }
        });

        viewRoomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showViewRoomDialog(roomFrame);
            }
        });

        roomPanel.add(addRoomButton);
        roomPanel.add(viewRoomButton);

        roomFrame.add(roomPanel);
        roomFrame.setVisible(true);
    }

    // Method to display the dialog for adding a room
    private static void showAddRoomDialog(JFrame parentFrame) {
        JDialog addRoomDialog = new JDialog(parentFrame, "Add a Room", true);
        addRoomDialog.setSize(400, 300);
        addRoomDialog.setLayout(new GridLayout(0, 2, 10, 10)); // Rows determined by components, 10px horizontal and vertical gap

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
        JLabel extraLabel1 = new JLabel();
        JTextField extraField1 = new JTextField();
        JLabel extraLabel2 = new JLabel();
        JTextField extraField2 = new JTextField();

        // ActionListener for typeComboBox to update additional fields based on selected room type
        typeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (typeComboBox.getSelectedItem().equals("Lab Room")) {
                    extraLabel1.setText("No. of PCs:");
                    extraLabel2.setText("Operating System:");
                } else {
                    extraLabel1.setText("Microphone Type:");
                    extraLabel2.setText("Tiered Seating (Y/N):");
                }
                addRoomDialog.revalidate(); // Refresh the dialog to update the layout
                addRoomDialog.repaint();
            }
        });

        // ActionListener for confirmButton to validate inputs and add room to the system
        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Validate inputs
                String roomIDStr = roomIDField.getText().trim();
                String roomNumberStr = roomNumberField.getText().trim();
                String floorStr = floorField.getText().trim();
                String capacityStr = capacityField.getText().trim();
                String type = (String) typeComboBox.getSelectedItem();
                String extra1 = extraField1.getText().trim();
                String extra2 = extraField2.getText().trim();

                if (roomIDStr.isEmpty() || roomNumberStr.isEmpty() || floorStr.isEmpty() || capacityStr.isEmpty()) {
                    JOptionPane.showMessageDialog(addRoomDialog, "Please fill in all required fields.");
                    return;
                }

                int roomID;
                int roomNumber;
                int floor;
                int capacity;

                try {
                    roomID = Integer.parseInt(roomIDStr);
                    roomNumber = Integer.parseInt(roomNumberStr);
                    floor = Integer.parseInt(floorStr);
                    capacity = Integer.parseInt(capacityStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addRoomDialog, "RoomID, Room number, floor, and capacity must be valid integers.");
                    return;
                }

                if (roomNumber <= 0 || floor <= 0 || capacity <= 0) {
                    JOptionPane.showMessageDialog(addRoomDialog, "Room number, floor, and capacity must be positive integers.");
                    return;
                }

                if (type.equals("Lab Room")) {
                    if (extra1.isEmpty() || extra2.isEmpty()) {
                        JOptionPane.showMessageDialog(addRoomDialog, "Please fill in all required fields.");
                        return;
                    }

                    int numOfPCs;
                    try {
                        numOfPCs = Integer.parseInt(extra1);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(addRoomDialog, "Number of PCs must be a valid integer.");
                        return;
                    }

                    if (numOfPCs <= 0) {
                        JOptionPane.showMessageDialog(addRoomDialog, "Number of PCs must be a positive integer.");
                        return;
                    }
                } else {
                    if (!extra2.equalsIgnoreCase("Y") && !extra2.equalsIgnoreCase("N")) {
                        JOptionPane.showMessageDialog(addRoomDialog, "Tiered seating must be indicated by 'Y' or 'N'.");
                        return;
                    }
                }

                // Add room to system
                String roomInfo = "Room ID: " + roomID + ", Room Number: " + roomNumber + ", Floor: " + floor + ", Capacity: " + capacity;
                if (type.equals("Lab Room")) {
                    roomInfo += ", No. of PCs: " + extra1 + ", Operating System: " + extra2;
                } else {
                    roomInfo += ", Microphone Type: " + extra1 + ", Tiered Seating: " + extra2;
                }
                roomInfoList.add(roomInfo);
                JOptionPane.showMessageDialog(addRoomDialog, "Room added successfully.");
                addRoomDialog.dispose();
            }
        });

        // Add components to the dialog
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
        addRoomDialog.add(extraLabel1);
        addRoomDialog.add(extraField1);
        addRoomDialog.add(extraLabel2);
        addRoomDialog.add(extraField2);
        addRoomDialog.add(new JLabel()); // Placeholder for empty cell
        addRoomDialog.add(confirmButton);

        addRoomDialog.setVisible(true);
    }

    // Method to display the dialog for viewing room details
    private static void showViewRoomDialog(JFrame parentFrame) {
        // View room dialog
        String roomID = JOptionPane.showInputDialog(parentFrame, "Enter Room ID:");
        // Retrieve room details using roomID and display in a dialog
        if (roomID != null && !roomID.isEmpty()) {
            boolean roomFound = false;
            for (String roomInfo : roomInfoList) {
                if (roomInfo.contains("Room ID: " + roomID)) {
                    JOptionPane.showMessageDialog(parentFrame, roomInfo);
                    roomFound = true;
                    break;
                }
            }
            if (!roomFound) {
                JOptionPane.showMessageDialog(parentFrame, "Room with ID " + roomID + " not found.");
            }
        }
    }

    // Method to display the booking management screen
    private static void showBookingManagementScreen() {
        JFrame bookingFrame = new JFrame("Booking Management");
        bookingFrame.setSize(600, 400);
        bookingFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Disposes only this frame
        bookingFrame.setLocationRelativeTo(null);

        JPanel bookingPanel = new JPanel(new GridLayout(3, 1));
        JButton addBookingButton = new JButton("Add a Booking");
        JButton viewBookingButton = new JButton("View a Booking");
        JButton deleteBookingButton = new JButton("Delete a Booking");

        // Add action listeners for booking management options
        addBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddBookingDialog(bookingFrame);
            }
        });

        viewBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showViewBookingDialog(bookingFrame);
            }
        });

        deleteBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showDeleteBookingDialog(bookingFrame);
            }
        });

        bookingPanel.add(addBookingButton);
        bookingPanel.add(viewBookingButton);
        bookingPanel.add(deleteBookingButton);

        bookingFrame.add(bookingPanel);
        bookingFrame.setVisible(true);
    }

    // Method to display the dialog for adding a booking
    private static void showAddBookingDialog(JFrame parentFrame) {
        JDialog addBookingDialog = new JDialog(parentFrame, "Add a Booking", true);
        addBookingDialog.setSize(400, 300);
        addBookingDialog.setLayout(new GridLayout(8, 2));

        // Components for adding a booking
        JLabel bookingIDLabel = new JLabel("Booking ID:");
        JTextField bookingIDField = new JTextField();
        JLabel roomIDLabel = new JLabel("Room ID:");
        JTextField roomIDField = new JTextField();
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField();
        JLabel timeLabel = new JLabel("Time:");
        JComboBox<String> timeComboBox = new JComboBox<>(new String[]{"09:00 – 11:00", "11:00 – 13:00", "13:00 - 15:00", "15:00 – 17:00", "09:00 – 13:00 (Morning)", "13:00 – 17:00 (Afternoon)", "09:00 – 17:00 (All day)"});
        JLabel contactPersonLabel = new JLabel("Contact Person:");
        JTextField contactPersonField = new JTextField();
        JLabel contactEmailLabel = new JLabel("Contact Email:");
        JTextField contactEmailField = new JTextField();
        JLabel contactPhoneLabel = new JLabel("Contact Phone:");
        JTextField contactPhoneField = new JTextField();

        // Confirm button to add the booking
        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Retrieve values from input fields
                String bookingIDStr = bookingIDField.getText().trim();
                String roomIDStr = roomIDField.getText().trim();
                String date = dateField.getText().trim();
                String time = (String) timeComboBox.getSelectedItem();
                String contactPerson = contactPersonField.getText().trim();
                String contactEmail = contactEmailField.getText().trim();
                String contactPhone = contactPhoneField.getText().trim();

                int bookingID;
                int roomID;

                try {
                    roomID = Integer.parseInt(roomIDStr);
                    bookingID = Integer.parseInt(bookingIDStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addBookingDialog, "BookingID and RoomID must be valid integers.");
                    return;
                }

                // Validate inputs
                if (bookingIDStr.isEmpty() || roomIDStr.isEmpty() || date.isEmpty() || contactPerson.isEmpty() || contactEmail.isEmpty() || contactPhone.isEmpty()) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please fill in all required fields.");
                    return;
                }

                if (!isValidDate(date)) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please enter a valid date in YYYY-MM-DD format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!isValidEmail(contactEmail)) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please enter a valid email address.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!isValidPhoneNumber(contactPhone)) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please enter a valid phone number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Ensure date is in the future
                try {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    Date parsedDate = dateFormat.parse(date);
                    Date currentDate = new Date();
                    if (parsedDate.before(currentDate)) {
                        JOptionPane.showMessageDialog(addBookingDialog, "Please enter a date in the future.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(addBookingDialog, "An error occurred while parsing the date.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Create a new Booking object
                int bookingIDInt = Integer.parseInt(bookingIDStr);
                int roomIDInt = Integer.parseInt(roomIDStr);

                // Parse the date input by the user
                Date dateObj;
                try {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    dateObj = dateFormat.parse(date);
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(addBookingDialog, "An error occurred while parsing the date.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Create a new Booking object
                Booking newBooking = new Booking(bookingIDInt, roomIDInt, dateObj, time, contactPerson, contactEmail, contactPhone);

                // Add the booking to the bookingList
                BookingManagementUI.bookingList.add(newBooking);

                // Dispose the dialog
                addBookingDialog.dispose();

                // Optionally, display a success message or perform other actions
                JOptionPane.showMessageDialog(parentFrame, "Booking added successfully.");
            }
        });

        // Add components to the dialog
        addBookingDialog.add(bookingIDLabel);
        addBookingDialog.add(bookingIDField);
        addBookingDialog.add(roomIDLabel);
        addBookingDialog.add(roomIDField);
        addBookingDialog.add(dateLabel);
        addBookingDialog.add(dateField);
        addBookingDialog.add(timeLabel);
        addBookingDialog.add(timeComboBox);
        addBookingDialog.add(contactPersonLabel);
        addBookingDialog.add(contactPersonField);
        addBookingDialog.add(contactEmailLabel);
        addBookingDialog.add(contactEmailField);
        addBookingDialog.add(contactPhoneLabel);
        addBookingDialog.add(contactPhoneField);
        addBookingDialog.add(confirmButton);

        addBookingDialog.setVisible(true);
    }

    // Method to display the dialog for viewing booking details
    private static void showViewBookingDialog(JFrame parentFrame) {
        String input = JOptionPane.showInputDialog(parentFrame, "Enter Booking ID:");
        if (input != null && !input.isEmpty()) {
            try {
                int bookingID = Integer.parseInt(input);
                boolean bookingFound = false;
                for (Booking booking : BookingManagementUI.bookingList) {
                    if (booking.getBookingID() == bookingID) {
                        showBookingDetails(parentFrame, booking);
                        bookingFound = true;
                        break;
                    }
                }
                if (!bookingFound) {
                    JOptionPane.showMessageDialog(parentFrame, "Booking with ID " + bookingID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(parentFrame, "Invalid booking ID. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Method to display booking details in a dialog
    private static void showBookingDetails(JFrame parentFrame, Booking booking) {
        String bookingDetails = "Booking ID: " + booking.getBookingID() + "\n";
        bookingDetails += "Room ID: " + booking.getRoomID() + "\n";

        // Format the date to display only the date portion
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(booking.getDate());
        bookingDetails += "Date: " + formattedDate + "\n";

        bookingDetails += "Time: " + booking.getTime() + "\n";
        bookingDetails += "Contact Person: " + booking.getContactPerson() + "\n";
        bookingDetails += "Contact Email: " + booking.getContactEmail() + "\n";
        bookingDetails += "Contact Phone: " + booking.getContactPhone();

        JOptionPane.showMessageDialog(parentFrame, bookingDetails, "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to delete a booking
    public static void showDeleteBookingDialog(JFrame parentFrame) {
        // Delete booking dialog
        String bookingIDInput = JOptionPane.showInputDialog(parentFrame, "Enter Booking ID:");
        if (bookingIDInput != null && !bookingIDInput.isEmpty()) {
            try {
                int bookingID = Integer.parseInt(bookingIDInput);
                Booking bookingToRemove = null;
                for (Booking booking : BookingManagementUI.bookingList) {
                    if (booking.getBookingID() == bookingID) {
                        bookingToRemove = booking;
                        break;
                    }
                }
                if (bookingToRemove != null) {
                    int confirmed = JOptionPane.showConfirmDialog(parentFrame,
                            "Are you sure you want to delete booking ID " + bookingID + "?", "Confirm Deletion",
                            JOptionPane.YES_NO_OPTION);

                    if (confirmed == JOptionPane.YES_OPTION) {
                        // Delete booking from system
                        BookingManagementUI.bookingList.remove(bookingToRemove);
                        JOptionPane.showMessageDialog(parentFrame, "Booking ID " + bookingID + " deleted successfully.");
                    }
                } else {
                    JOptionPane.showMessageDialog(parentFrame, "Booking with ID " + bookingID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(parentFrame, "Invalid booking ID. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Method to display the help message
    private static void showHelpMessage(JFrame parentFrame) {
        // Help message dialog
        StringBuilder helpMessage = new StringBuilder();
        helpMessage.append("Room Booking System Help\n\n\n");
        helpMessage.append("Add a Room: Allows the user to add a new room to the system.\n");
        helpMessage.append("\nView a Room: Allows the user to view details of a specific room in the system.\n");
        helpMessage.append("\nAdd a Booking: Allows the user to add a new booking for a room.\n");
        helpMessage.append("\nView a Booking: Allows the user to view details of a specific booking.\n");
        helpMessage.append("\nDelete a Booking: Allows the user to delete a booking from the system.\n");
        helpMessage.append("\nExit: Exit the Room Booking System.\n");

        JOptionPane.showMessageDialog(parentFrame, helpMessage.toString(), "Help", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to validate date format
    private static boolean isValidDate(String date) {
        // Simple date format validation (YYYY-MM-DD)
        return date.matches("\\d{4}-\\d{2}-\\d{2}");
    }

    // Method to validate email format
    private static boolean isValidEmail(String email) {
        // Simple email format validation
        return email.matches("\\b[\\w.%-]+@[-.\\w]+\\.[A-Za-z]{2,4}\\b");
    }

    // Method to validate phone number format
    private static boolean isValidPhoneNumber(String phoneNumber) {
        // Simple phone number format validation (11 digits)
        return phoneNumber.matches("\\d{11}");
    }
}
