# 🧬 Genetic Variant Analyzer (Java)

This is a simple **bioinformatics-inspired tool written in Java** that compares
two DNA sequences and detects differences between them.

The project models how **genetic variants** are identified by
computational systems and demonstrates **Object-Oriented Programming
(OOP)** concepts such as inheritance, abstraction, encapsulation, and
polymorphism.

This project was built as a learning exercise to explore **Java OOP
design while implementing a simplified genetic analysis pipeline**.

------------------------------------------------------------------------

# 🚀 Features

-   Compare two DNA sequences
-   Detect **single-letter mutations (SNPs)**
-   Detect **insertions**
-   Detect **deletions**

Example output:

    Genetic Variant Analyzer

    Reference: ATGCCGTAA
    Sample:    ATGACGTGA

    Detected Variants:

    SNP at position 4 : C -> A
    SNP at position 8 : A -> G

------------------------------------------------------------------------

# 🧠 Understanding the Problem 

DNA can be thought of as a **long string made from four characters**:

    A
    T
    G
    C

Example DNA sequence:

    ATGCCGTAA

To detect mutations, we simply **compare two sequences**:

    Reference: ATGCCGTAA
    Sample:    ATGACGTGA

If characters differ at a position, the program identifies the
difference as a **variant**.

------------------------------------------------------------------------

# 🔬 Types of Variants Detected

## 1️⃣ SNP (Single Nucleotide Polymorphism)

A **single letter change** in the sequence.

Example:

    Reference: ATGCCGTAA
    Sample:    ATGACGTAA
                  ↑

Output:

    SNP at position 4 : C -> A

------------------------------------------------------------------------

## 2️⃣ Insertion

Extra letters appear in the sample sequence.

    Reference: ATGCCGT
    Sample:    ATGACCGT
                ↑

Output:

    Insertion at position 4 : inserted A

------------------------------------------------------------------------

## 3️⃣ Deletion

Letters are missing in the sample sequence.

    Reference: ATGCCGT
    Sample:    ATGCGT
                 ↑

Output:

    Deletion at position 4 : deleted C

------------------------------------------------------------------------

# ⚙️ How the Program Works

1.  Two DNA sequences are provided to the system
2.  The sequences are parsed and stored as objects
3.  The system compares them character by character
4.  When a difference is detected, the program creates a **Variant
    object**
5.  Each variant describes itself using polymorphism

------------------------------------------------------------------------

# 🏗️ Project Architecture

    genetic-variant-analyzer
    │
    ├── model
    │   ├── DNASequence.java
    │   ├── Variant.java
    │   ├── SNP.java
    │   ├── Insertion.java
    │   └── Deletion.java
    │
    ├── service
    │   ├── VariantDetector.java
    │   └── VariantAnalyzer.java
    │
    ├── utils
    │   └── SequenceParser.java
    │
    └── Main.java

### Model Layer

Defines the core data structures used by the system.

-   `DNASequence` --- Represents a DNA sequence
-   `Variant` --- Abstract class representing a genetic difference
-   `SNP`, `Insertion`, `Deletion` --- Specific mutation types

### Service Layer

Handles the analysis logic.

-   `VariantDetector` --- Compares sequences and detects variants
-   `VariantAnalyzer` --- Coordinates the analysis process

### Utility Layer

Helper tools used across the system.

-   `SequenceParser` --- Cleans and validates DNA sequences

------------------------------------------------------------------------

# ▶️ Running the Program

Compile the project:

    javac Main.java

Run the program:

    java Main

