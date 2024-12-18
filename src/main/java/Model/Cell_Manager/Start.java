package Model.Cell_Manager;

// Concrete subclasses
class Start extends Cell {
    public Start() {
        super();
    }

    @Override
    public String getDescription() {
        return "This is the Start cell. Collect $200!";
    }
}
