package model;

public class Insertion extends Variant{

    private String insertedSequence;

    public Insertion(int position, String insertedSequence){
        super(position);
        this.insertedSequence = insertedSequence;
    }

    @Override
    public String describe(){
        return "Insertion at position " + position + " : inserted " + insertedSequence;
    }
}
