package service;
import java.util.List;
import model.DNASequence;
import model.Variant;

public class VariantAnalyzer {
    
    private VariantDetector detector;

    public VariantAnalyzer() {
        this.detector = new VariantDetector();
    }

    public List<Variant> analyze(DNASequence reference, DNASequence sample) {
        return detector.detect(reference, sample);
    }

}
