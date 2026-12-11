// a flight instance on a date/time
class Journey {
    private int startTime;       // HHmm
    private int journeyTime;     // minutes
    private String planeNumber;
    private String locationFrom;
    private String locationTo;
    private String date;         // "dd/MM/yyyy"

    public Journey(int startTime, int journeyTime, String planeNumber, String locationFrom, String locationTo, String date) {
        this.startTime = startTime;
        this.journeyTime = journeyTime;
        this.planeNumber = planeNumber;
        this.locationFrom = locationFrom;
        this.locationTo = locationTo;
        this.date = date;
    }

    public int getStartTime() { return startTime; }
    public void setStartTime(int startTime) { this.startTime = startTime; }

    public int getJourneyTime() { return journeyTime; }
    public void setJourneyTime(int journeyTime) { this.journeyTime = journeyTime; }

    public String getPlaneNumber() { return planeNumber; }
    public void setPlaneNumber(String planeNumber) { this.planeNumber = planeNumber; }

    public String getLocationFrom() { return locationFrom; }
    public void setLocationFrom(String locationFrom) { this.locationFrom = locationFrom; }

    public String getLocationTo() { return locationTo; }
    public void setLocationTo(String locationTo) { this.locationTo = locationTo; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public void printDetails() {
        System.out.println("Start Time: " + startTime);
        System.out.println("Journey Time: " + journeyTime);
        System.out.println("Plane Number: " + planeNumber);
        System.out.println("From: " + locationFrom);
        System.out.println("To: " + locationTo);
        System.out.println("Date: " + date);
    }
}