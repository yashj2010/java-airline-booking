// one seat
class Seat {
    private String seatTypeClass;
    private double seatPrice;
    private int personBooked;

    public Seat(String seatTypeClass, double seatPrice, int personBookedID) {
        this.seatTypeClass = seatTypeClass;
        this.seatPrice = seatPrice;
        this.personBooked = personBookedID;
    }

    public String getSeatTypeClass() { return seatTypeClass; }
    public void setSeatTypeClass(String seatTypeClass) { this.seatTypeClass = seatTypeClass; }

    public double getSeatPrice() { return seatPrice; }
    public void setSeatPrice(double seatPrice) { this.seatPrice = seatPrice; }

    public int getPersonBooked() { return personBooked; }
    public void setPersonBooked(int personBooked) { this.personBooked = personBooked; }

    public void printDetails() {
        System.out.println("Seat Type: " + seatTypeClass);
        System.out.println("Seat Price: " + seatPrice);
        System.out.println("Person Booked (ID): " + personBooked);
    }
}
