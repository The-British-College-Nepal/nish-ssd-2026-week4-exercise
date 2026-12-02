package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 *
 * @author mdixon
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     *
     * @param a the array for which the length is required.
     * @return the length of the array, or 0 if the array is null.
     */
    public int getArrayLength(Object[] a) {
        // Defensive check: a null array has no length, so return 0 on purpose.
        // The old version returned 0 only by accident, because the
        // NullPointerException was caught and silently ignored.
        if (a == null) {
            return 0;
        }

        // Every Java array stores its size in the length field, so we can
        // read it directly. This runs in constant time and uses no exceptions
        // or loops, unlike the anti-pattern it replaces.
        return a.length;
    }
}