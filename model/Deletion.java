package model;

public class Deletion extends Variant {

    private String deletedSequence;

    public Deletion(int position, String deletedSequence) {
        super(position);
        this.deletedSequence = deletedSequence;
    }

    @Override
    public String describe() {
        return "Deletion at position " + position +
               " : deleted " + deletedSequence;
    }

}