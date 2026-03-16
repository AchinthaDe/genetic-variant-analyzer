package model;

public abstract class Variant {
    
    protected int position;

    public Variant (int position){
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    public abstract String describe();
}
