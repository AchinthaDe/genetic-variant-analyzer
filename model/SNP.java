package model;

public class SNP extends Variant {
    
    private char referenceBase;
    private char sampleBase;

    public SNP (int position, char referenceBase, char sampleBase){
        super(position);
        this.referenceBase = referenceBase;
        this.sampleBase = sampleBase;
    }


    public String describe(){
        return "SNP at position " + position + " : " + referenceBase + "->" + sampleBase;
    }

}


