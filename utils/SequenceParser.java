package utils;
import model.DNASequence;

public class SequenceParser {

    public static DNASequence parse(String input) {
        input = input.toUpperCase();
        return new DNASequence(input);
    }

}