import java.util.Map;

public class SpeedRule implements Rule{
    private final Map<CarType, Integer>Limits = Map.of(
         CarType.PRIVATE,80,CarType.TRUCK,60,CarType.BUS,65
    );
    @Override
    public Violation checkConditions(Observation observation) {
        Integer limit = Limits.get(observation.getCarType());
        if (limit == null) {
            return null;
        }
        if(observation.getSpeed() > limit){
            String message = "speed of " + observation.getSpeed() + " exceeded max allowed " + limit;
            //Assuming that speed violation fees is 300 regardless carType
            return new Violation(message, 300);
        }
        return null;
    }
}
