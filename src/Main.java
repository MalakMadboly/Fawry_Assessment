import java.util.Date;

public class Main {
    public static void main(String[] args) {
      RadarSystem rs = new RadarSystem();
      rs.addRule(new SeatbeltRule());
      rs.addRule(new SpeedRule());
      Observation obs1 = new Observation("ABC1234", new Date(), CarType.PRIVATE, 94, false);
      rs.processObservation(obs1);
      System.out.println(rs.getFines());
      System.out.println(rs.getViolationCounts());
    }
}