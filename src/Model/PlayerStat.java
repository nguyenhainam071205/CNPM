package Model;

public class PlayerStat extends Player {
    private float totalScore;
    private float totalOpponentScore;
    private float instantEloCoefficient;

    public PlayerStat(int id, String name, String nationality, String notes,
                      int yearOfBirth, float eloCoefficient, int isUnpaired,
                      float totalScore, float totalOpponentScore, float instantEloCoefficient) {
        super(id, name, nationality, notes, yearOfBirth, eloCoefficient, isUnpaired);
        this.totalScore = totalScore;
        this.totalOpponentScore = totalOpponentScore;
        this.instantEloCoefficient = instantEloCoefficient;
    }

    public float getTotalScore() {
        return totalScore;
    }

    public float getTotalOpponentScore() {
        return totalOpponentScore;
    }

    public float getInstantEloCoefficient() {
        return instantEloCoefficient;
    }
}
