public class Violation {
    private String ruleName;
    private double fee;
    public Violation(String ruleName,double fee){
        this.ruleName=ruleName;
        this.fee=fee;
    }
  public String getRuleName() {
        return ruleName;
    }
    public double getFee() {
        return fee;
    }
}
