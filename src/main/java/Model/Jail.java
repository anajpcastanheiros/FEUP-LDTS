package Model;

class Jail extends Cell {
    public Jail() {
        super();
    }

    @Override
    public String getDescription() {
        return "This is the Jail cell. You're stuck here!";
    }
}
