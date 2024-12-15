package Model;

// Concrete subclasses
class Start extends Cell {
    public Start() {
        super("Start");
    }

    @Override
    public String getDescription() {
        return "This is the Start cell. Collect $200!";
    }
}
