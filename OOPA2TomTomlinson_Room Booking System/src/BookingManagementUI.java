import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class BookingManagementUI {
    static ArrayList<Booking> bookingList = new ArrayList<>();
    static int nextBookingID = 1;

    // Method to display the booking management screen
    private static void showBookingManagementScreen() {
        // Create the main frame for the booking management application
        JFrame bookingFrame = new JFrame("Booking Management");
        bookingFrame.setSize(600, 400); // Set frame size
        bookingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set default close operation
        bookingFrame.setLocationRelativeTo(null); // Center the frame on the screen

        // Create a panel to hold the booking management buttons (Add, View, and Delete a Booking)
        JPanel bookingPanel = new JPanel(new GridLayout(3, 1)); // Use GridLayout with 3 rows and 1 column
        JButton addBookingButton = new JButton("Add a Booking"); // Button to add a new booking
        JButton viewBookingButton = new JButton("View a Booking"); // Button to view booking details
        JButton deleteBookingButton = new JButton("Delete a Booking"); // Button to delete a booking

        // Add action listeners to the buttons
        addBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call method to show the dialog for adding a booking
                showAddBookingDialog(bookingFrame);
            }
        });

        viewBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call method to show the dialog for viewing a booking
                showViewBookingDialog(bookingFrame);
            }
        });

        deleteBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Call method from RoomBookingSystemUI to show the dialog for deleting a booking
                RoomBookingSystemUI.showDeleteBookingDialog(bookingFrame);
            }
        });

        // Add buttons to the panel
        bookingPanel.add(addBookingButton);
        bookingPanel.add(viewBookingButton);
        bookingPanel.add(deleteBookingButton);

        // Add panel to the main frame
        bookingFrame.add(bookingPanel);
        bookingFrame.setVisible(true); // Make the frame visible
    }

    // Method to display the dialog for adding a new booking
    private static void showAddBookingDialog(JFrame parentFrame) {
        // Create a dialog to add a booking, with a title and modal setting
        JDialog addBookingDialog = new JDialog(parentFrame, "Add a Booking", true);
        addBookingDialog.setSize(400, 300); // Set dialog size
        addBookingDialog.setLayout(new GridLayout(8, 2)); // Use GridLayout with 8 rows and 2 columns

        // Create labels and text fields for entering booking information
        JLabel bookingIDLabel = new JLabel("Booking ID:");
        JTextField bookingIDField = new JTextField(String.valueOf(nextBookingID));
        bookingIDField.setEditable(false); // Booking ID field is not editable by the user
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

        // Create button to confirm booking addition
        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Retrieve and validate user input
                String roomIDString = roomIDField.getText();
                int roomID;
                try {
                    roomID = Integer.parseInt(roomIDString); // Parse room ID from string to integer
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please enter a valid integer for Room ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String dateString = dateField.getText();
                Date date;
                try {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    date = dateFormat.parse(dateString); // Parse date from string to Date object
                    // Ensure that the parsed date is in the future
                    if (date.before(new Date())) {
                        JOptionPane.showMessageDialog(addBookingDialog, "Please enter a future date.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(addBookingDialog, "Please enter a valid date in YYYY-MM-DD format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String time = (String) timeComboBox.getSelectedItem(); // Get selected time from combo box
                String contactPerson = contactPersonField.getText();
                String contactEmail = contactEmailField.getText();
                String contactPhone = contactPhoneField.getText();

                // Create a new Booking object and add it to the booking list
                Booking newBooking = new Booking(nextBookingID, roomID, date, time, contactPerson, contactEmail, contactPhone);
                bookingList.add(newBooking);
                nextBookingID++; // Increment the next booking ID for future bookings

                // Close the dialog
                addBookingDialog.dispose();
            }
        });

        // Add labels, fields, and button to the dialog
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

        // Make the dialog visible
        addBookingDialog.setVisible(true);
    }

    // Method to display the dialog for viewing a booking
    private static void showViewBookingDialog(JFrame parentFrame) {
        // Prompt user to enter booking ID
        String input = JOptionPane.showInputDialog(parentFrame, "Enter Booking ID:");
        if (input != null && !input.isEmpty()) {
            try {
                int bookingID = Integer.parseInt(input); // Parse booking ID from string to integer
                Booking booking = getBookingByID(bookingID);
                if (booking != null) {
                    // If booking is found, show its details
                    showBookingDetails(parentFrame, booking);
                } else {
                    // If booking is not found, display an error message
                    JOptionPane.showMessageDialog(parentFrame, "Booking with ID " + bookingID + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                // If invalid booking ID is entered, display an error message
                JOptionPane.showMessageDialog(parentFrame, "Invalid booking ID. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Method to display booking details in a dialog
    private static void showBookingDetails(JFrame parentFrame, Booking booking) {
        // Create a string with booking details
        String bookingDetails = "Booking ID: " + booking.getBookingID() + "\n";
        bookingDetails += "Room ID: " + booking.getRoomID() + "\n";
        bookingDetails += "Date: " + booking.getDate() + "\n";
        bookingDetails += "Time: " + booking.getTime() + "\n";
        bookingDetails += "Contact Person: " + booking.getContactPerson() + "\n";
        bookingDetails += "Contact Email: " + booking.getContactEmail() + "\n";
        bookingDetails += "Contact Phone: " + booking.getContactPhone();

        // Display booking details in a dialog
        JOptionPane.showMessageDialog(parentFrame, bookingDetails, "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to get a booking by its ID
    private static Booking getBookingByID(int bookingID) {
        // Iterate through the booking list to find the booking with the specified ID
        for (Booking booking : bookingList) {
            if (booking.getBookingID() == bookingID) {
                return booking; // Return the booking if found
            }
        }
        return null; // Return null if booking with given ID is not found
    }
}
