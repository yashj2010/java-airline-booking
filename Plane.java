// describes a plane and its seat map
class Plane {
    private String planeModel;
    private String planeNumber;
    private int planeSeatingRows;
    private int planeSeatingColumns;
    private int businessClassRows;
    private double economySeatPrice;
    private double businessClassSeatPrice;
    private double costPerKm;
    private Seat[][] seats;

    public Plane(String planeModel, String planeNumber, int planeSeatingRows, int planeSeatingColumns,
                 int businessClassRows, double economySeatPrice, double businessClassSeatPrice, double costPerKm) {
        this.planeModel = planeModel;
        this.planeNumber = planeNumber;
        this.planeSeatingRows = planeSeatingRows;
        this.planeSeatingColumns = planeSeatingColumns;
        this.businessClassRows = businessClassRows;
        this.economySeatPrice = economySeatPrice;
        this.businessClassSeatPrice = businessClassSeatPrice;
        this.costPerKm = costPerKm;

        // rows x cols (not flipped)
        this.seats = new Seat[this.planeSeatingRows][this.planeSeatingColumns];

        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (r < this.businessClassRows) {
                    seats[r][c] = new Seat("Business", this.businessClassSeatPrice, 0);
                } else {
                    seats[r][c] = new Seat("Economy", this.economySeatPrice, 0);
                }
            }
        }
    }

    // basic getters/setters
    public String getplaneModel() { return planeModel; }
    public void setplaneModel(String planeModel) { this.planeModel = planeModel; }

    public String getplaneNumber() { return planeNumber; }
    public void setplaneNumber(String planeNumber) { this.planeNumber = planeNumber; }

    public int getplaneSeatingRows() { return planeSeatingRows; }
    public void setplaneSeatingRows(int planeSeatingRows) { this.planeSeatingRows = planeSeatingRows; }

    public int getplaneSeatingColumns() { return planeSeatingColumns; }
    public void setplaneSeatingColumns(int planeSeatingColumns) { this.planeSeatingColumns = planeSeatingColumns; }

    public int getBusinessClassRows() { return businessClassRows; }
    public void setBusinessClassRows(int businessClassRows) { this.businessClassRows = businessClassRows; }

    public double getEconomySeatPrice() { return economySeatPrice; }
    public void setEconomySeatPrice(double economySeatPrice) { this.economySeatPrice = economySeatPrice; }

    public double getBusinessClassSeatPrice() { return businessClassSeatPrice; }
    public void setBusinessClassSeatPrice(double businessClassSeatPrice) { this.businessClassSeatPrice = businessClassSeatPrice; }

    public double getCostPerKm() { return costPerKm; }
    public void setCostPerKm(double costPerKm) { this.costPerKm = costPerKm; }

    public Seat[][] getSeats() { return seats; }
    public void setSeats(Seat[][] seats) { this.seats = seats; }

    // prints some info and then every seat (simple)
    public void printDetails() {
        System.out.println("plane Model: " + planeModel);
        System.out.println("plane Number: " + planeNumber);
        System.out.println("Seating Rows: " + planeSeatingRows);
        System.out.println("Seating Columns: " + planeSeatingColumns);
        System.out.println("Business Class Rows: " + businessClassRows);
        System.out.println("Economy Seat Price: " + economySeatPrice);
        System.out.println("Business Class Seat Price: " + businessClassSeatPrice);
        System.out.println("Cost Per Kilometer: " + costPerKm);

        for (Seat[] row : seats) {
            for (Seat num : row) {
                num.printDetails();
            }
        }
    }

    // reset all seats to empty again
    public void clearSeats() {
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (r < this.businessClassRows) {
                    seats[r][c] = new Seat("Business", this.businessClassSeatPrice, 0);
                } else {
                    seats[r][c] = new Seat("Economy", this.economySeatPrice, 0);
                }
            }
        }
    }
}