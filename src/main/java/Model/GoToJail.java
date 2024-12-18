package Model;

class GoToJail extends Cell {
    private Player player;
    private boolean jail;

    public GoToJail() {
        super();
    }
    
    public void goToJail(){
        player.setState(jail);   
    }

    @Override
    public String getDescription() {
        return "Go directly to Jail. Do not pass Start!";
    }
}
