package Model;

public class PlayerStat extends Player{
    private float totalScore;
    private float totalOpponentScore;
    private float instantEloCoefficient;

    public PlayerStat(int id, String name, String nationality, int yearOfBirth, float eloCoefficient,
                      float totalScore, float totalOpponentScore, float instantEloCoefficient) {
        super(id, name, nationality, yearOfBirth, eloCoefficient);
        this.totalScore = totalScore;
        this.totalOpponentScore = totalOpponentScore;
        this.instantEloCoefficient = instantEloCoefficient;
    }

    public PlayerStat(int id, String name) {
        super(id, name);
    }

    public float getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(float totalScore) {
        this.totalScore = totalScore;
    }

    public float getTotalOpponentScore() {
        return totalOpponentScore;
    }

    public void setTotalOpponentScore(float totalOpponentScore) {
        this.totalOpponentScore = totalOpponentScore;
    }

    public float getInstantEloCoefficient() {
        return instantEloCoefficient;
    }

    public void setInstantEloCoefficient(float instantEloCoefficient) {
        this.instantEloCoefficient = instantEloCoefficient;
    }
}
