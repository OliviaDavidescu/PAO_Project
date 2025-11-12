package Users;

public class Driver extends User {
    private String carNumber;

    public Driver(String firstName, String lastName, String phoneNumber, String carNumber) {
        super(firstName, lastName, phoneNumber);
        this.carNumber = carNumber;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    @Override
    public String toString() {
        return "///  Your Driver's Info: " + '\n' +
                " ~ Name: " + getFirstName() + getLastName() + '\n' +
                " ~ Phone Number: " + getPhoneNumber() + '\n' +
                " ~ Car Number: " + carNumber;
    }
}