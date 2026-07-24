public class SeatbeltRule implements Rule {
    @Override
    public Violation checkConditions(Observation observation) {
        if(!observation.isSeatbeltFastened())
        {

            return new Violation("Seatbelt Not Fastened",100);
        }
        return null;
    }
}