package Model;

class Jail extends Cell {
    public Jail() {
        super("Jail");
    }

    @Override
    public String getDescription() {
        return "This is the Jail cell. You're stuck here!";
    }
}
