import java.util.Date;

public class Observation {
    private final String plate;
    private final Date date;
    private final CarType carType;
    private final int speed;
    private final boolean seatbeltFastened;
    public Observation(String plate, Date date, CarType carType, int speed, boolean seatbeltFastened)
    {
        this.plate=plate;
        this.date=date;
        this.carType=carType;
        this.speed=speed;
        this.seatbeltFastened=seatbeltFastened;
    }
    public String getPlate() {
        return plate;
    }
    public CarType getCarType() {
        return carType;
    }
    public int getSpeed() {
        return speed;
    }
    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
    public Date getDate() {
        return date;
    }
}
