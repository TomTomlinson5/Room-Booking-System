// Define a class to represent a room
class Room {
    // Room attributes
    private int roomID; // Unique identifier for the room
    private int roomNumber; // Room number
    private int floor; // Floor on which the room is located
    private int capacity; // Capacity of the room (number of people it can accommodate)

    // Constructor to initialize Room object with provided attributes
    public Room(int roomID, int roomNumber, int floor, int capacity) {
        this.roomID = roomID;
        this.roomNumber = roomNumber;
        this.floor = floor;
        this.capacity = capacity;
    }

    // Getter methods for retrieving room attributes
    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}

// Define a subclass of Room for representing lab rooms
class LabRoom extends Room {
    // Additional attributes specific to lab rooms
    private int numOfPCs; // Number of PCs in the lab
    private String operatingSystem; // Operating system installed on lab computers

    // Constructor to initialize LabRoom object with provided attributes
    public LabRoom(int roomID, int roomNumber, int floor, int capacity, int numOfPCs, String operatingSystem) {
        // Call superclass constructor to initialize common room attributes
        super(roomID, roomNumber, floor, capacity);
        this.numOfPCs = numOfPCs;
        this.operatingSystem = operatingSystem;
    }

    // Getter and setter methods for lab room specific attributes
    public int getNumOfPCs() {
        return numOfPCs;
    }

    public void setNumOfPCs(int numOfPCs) {
        this.numOfPCs = numOfPCs;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }
}

// Define another subclass of Room for representing lecture halls
class LectureHall extends Room {
    // Additional attributes specific to lecture halls
    private String microphoneType; // Type of microphone available in the lecture hall
    private boolean tieredSeating; // Indicates whether the seating arrangement is tiered or not

    // Constructor to initialize LectureHall object with provided attributes
    public LectureHall(int roomID, int roomNumber, int floor, int capacity, String microphoneType, boolean tieredSeating) {
        // Call superclass constructor to initialize common room attributes
        super(roomID, roomNumber, floor, capacity);
        this.microphoneType = microphoneType;
        this.tieredSeating = tieredSeating;
    }

    // Getter and setter methods for lecture hall specific attributes
    public String getMicrophoneType() {
        return microphoneType;
    }

    public void setMicrophoneType(String microphoneType) {
        this.microphoneType = microphoneType;
    }

    public boolean isTieredSeating() {
        return tieredSeating;
    }

    public void setTieredSeating(boolean tieredSeating) {
        this.tieredSeating = tieredSeating;
    }
}
