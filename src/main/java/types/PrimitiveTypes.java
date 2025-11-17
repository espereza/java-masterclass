package types;

/**
 * In Java, primitive types are the most basic data types.
 */
public class PrimitiveTypes {

    // Whole number
    byte binary;
    short shortNumber;
    int number;
    long longNumber;

    // Real number (floating point or decimal)
    float floatingPoint;
    double largerFloatingPoint;

    // Single character
    char character;

    // Boolean
    boolean logical;

    void printIntValueRange() {
        System.out.println("Integer value range (" + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE + ")");
    }

}
