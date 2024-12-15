package Model;

// Abstract Cell class
abstract class Cell {
    private String name;

    public Cell(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String getDescription();
}

