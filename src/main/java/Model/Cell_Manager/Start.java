package Model.Cell_Manager;


public class Start extends Cell {

    public Start() {
        super();
    }

    public int getMoney(){
        return 200;
    }

    @Override
    public String getDescription() {
        return "This is the Start cell. Collect $200!";
    }
}
