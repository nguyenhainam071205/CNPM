package Model;

public class Player {
    protected int id;
    protected String name;
    protected String nationality;
    protected String notes;
    protected int yearOfBirth;
    protected float eloCoefficient;
    protected int isUnpaired;

    public Player(int id, String name, String nationality, String notes, int yearOfBirth, float eloCoefficient, int isUnpaired) {
        this.id = id;
        this.name = name;
        this.nationality = nationality;
        this.notes = notes;
        this.yearOfBirth = yearOfBirth;
        this.eloCoefficient = eloCoefficient;
        this.isUnpaired = isUnpaired;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }
}
