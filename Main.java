import java.util.List;
import model.DNASequence;
import model.Variant;
import service.VariantAnalyzer;
import utils.SequenceParser;

public class Main {

    public static void main(String[] args) {

        DNASequence reference = SequenceParser.parse("ATGCCGTAA");
        DNASequence sample = SequenceParser.parse("ATGACGTGA");

        VariantAnalyzer analyzer = new VariantAnalyzer();

        List<Variant> variants = analyzer.analyze(reference, sample);

        System.out.println("Detected Variants:");

        for (Variant v : variants) {
            System.out.println(v.describe());
        }

    }

}