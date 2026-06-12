public class VIPUser extends User{
    private int bonusPoints;

    public VIPUser(Long id, String fullName, String email, int age, int bonusPoints) {
        super(id, fullName, email, age);
        this.bonusPoints = bonusPoints;
    }

    public int getBonusPoints() {
        return bonusPoints;
    }

    public void setBonusPoints(int bonusPoints) {
        this.bonusPoints = bonusPoints;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("bonusPoints:"+this.bonusPoints);
    }
}
