public class Term {
    private double coefficient;
    private int power;

    /**
     * Constructs a Term with the given coefficient and power.
     */
    public Term(double coefficient, int power) {
        // TODO: Initialize instance variables
    }

    /**
     * Returns the coefficient of this term.
     */
    public double getCoefficient() {
        // TODO: Return coefficient
        return 0.0;
    }

    /**
     * Returns the power (degree) of this term.
     */
    public int getPower() {
        // TODO: Return power
        return 0;
    }

    /**
     * Returns a new Term equal to the sum of this term and other.
     * Precondition: this.power == other.power (like powers).
     */
    public Term add(Term other) {
        // TODO: Combine coefficients for like powers and return a new Term
        return null;
    }

    /**
     * Returns a string representation of this term.
     */
    @Override
    public String toString() {
        // TODO: Format term (e.g., power == 0 -> constant, power == 1 -> x, power > 1 -> x^power)
        return "";
    }
}
