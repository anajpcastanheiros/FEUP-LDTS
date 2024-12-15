package Model;

class GoToJail extends Cell {
    public GoToJail() {
        super("Go To Jail");
    }

    @Override
    public String getDescription() {
        return "Go directly to Jail. Do not pass Start!";
    }
}
