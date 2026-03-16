package service;
import java.util.ArrayList;
import java.util.List;
import model.DNASequence;
import model.Deletion;
import model.Insertion;
import model.SNP;
import model.Variant;

public class VariantDetector {
    
    public List<Variant> detect(DNASequence reference, DNASequence sample) {

        List<Variant> variants = new ArrayList<>();

        String ref = reference.getSequence();
        String sam = sample.getSequence();

        int minLength = Math.min(ref.length(), sam.length());

        for (int i = 0; i < minLength; i++) {

            if (ref.charAt(i) != sam.charAt(i)) {
                variants.add(new SNP(i + 1, ref.charAt(i), sam.charAt(i)));
            }

        }

        if (sam.length() > ref.length()) {

            String inserted = sam.substring(ref.length());
            variants.add(new Insertion(ref.length() + 1, inserted));

        } else if (ref.length() > sam.length()) {

            String deleted = ref.substring(sam.length());
            variants.add(new Deletion(sam.length() + 1, deleted));

        }

        return variants;

    }
}
