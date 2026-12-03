import java.util.ListIterator;

public class PolynomialTester {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testTermBasicsAndAdd();
        testTermFormatting();
        testEmptyPolynomialAndIterator();
        testAddTermAndLikePowerCombining();
        testToStringFormatting();
        testPolynomialAddNonMutating();
        testPolynomialMultiplyAndLikePowers();
        testIteratorEdgeCasesAndSafety();
        testPascalsTriangleCoefficients();
        testDescendingOrder();

        System.out.println("========================================");
        System.out.println("Test Summary: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testTermBasicsAndAdd() {
        System.out.println("--- Testing Term Construction, Accessors, and add() ---");

        Term t1 = new Term(3.5, 2);
        assertEqualsDouble(3.5, t1.getCoefficient(), "Term(3.5, 2) coefficient");
        assertEqualsInt(2, t1.getPower(), "Term(3.5, 2) power");

        Term t2 = new Term(-1.5, 2);
        Term sum = t1.add(t2);
        assertEqualsDouble(2.0, sum.getCoefficient(), "Like-power sum coefficient (3.5 + -1.5)");
        assertEqualsInt(2, sum.getPower(), "Like-power sum preserves power");

        // Ensure Term.add returns a new Term rather than mutating operands
        assertEqualsDouble(3.5, t1.getCoefficient(), "Term.add does not mutate left operand");
        assertEqualsDouble(-1.5, t2.getCoefficient(), "Term.add does not mutate right operand");

        // Opposite coefficients summing to 0.0
        Term zeroSum = new Term(4.0, 3).add(new Term(-4.0, 3));
        assertEqualsDouble(0.0, zeroSum.getCoefficient(), "Opposite coefficients sum to 0.0");
        assertEqualsInt(3, zeroSum.getPower(), "Zero-coefficient sum retains power");
    }

    private static void testTermFormatting() {
        System.out.println("--- Testing Term.toString() ---");

        String p2 = new Term(3.0, 2).toString();
        assertTrue(p2.contains("3.0") && p2.contains("2"), "Power > 1 term includes coeff and power: " + p2);

        String p1 = new Term(4.0, 1).toString();
        assertTrue(p1.contains("4.0") && p1.contains("x"), "Power == 1 term includes coeff and x: " + p1);

        String p0 = new Term(7.0, 0).toString();
        assertTrue(p0.contains("7.0"), "Power == 0 term includes constant value: " + p0);
    }

    private static void testEmptyPolynomialAndIterator() {
        System.out.println("--- Testing Empty Polynomial and iterator() ---");

        Polynomial empty = new Polynomial();
        assertEquals("0", empty.toString(), "Empty polynomial toString() returns \"0\"");

        ListIterator<Term> it = empty.iterator();
        assertNotNull(it, "Polynomial.iterator() should not return null");
        assertTrue(!it.hasNext(), "Iterator on empty polynomial hasNext() is false");
    }

    private static void testAddTermAndLikePowerCombining() {
        System.out.println("--- Testing addTerm() and Combining Like Powers ---");

        Polynomial p = new Polynomial();
        p.addTerm(3.0, 2);
        p.addTerm(5.0, 0);
        p.addTerm(2.0, 2); // Should combine with existing x^2 term -> 5.0 * x^2

        int count = 0;
        double coeffAtPower2 = Double.NaN;
        double coeffAtPower0 = Double.NaN;

        ListIterator<Term> it = p.iterator();
        while (it.hasNext()) {
            Term curr = it.next();
            count++;
            if (curr.getPower() == 2) {
                coeffAtPower2 = curr.getCoefficient();
            } else if (curr.getPower() == 0) {
                coeffAtPower0 = curr.getCoefficient();
            }
        }

        assertEqualsInt(2, count, "Combining like power does not duplicate nodes");
        assertEqualsDouble(5.0, coeffAtPower2, "Combined power 2 coefficient is 3.0 + 2.0");
        assertEqualsDouble(5.0, coeffAtPower0, "Power 0 coefficient remains 5.0");

        // Adding a term that cancels an existing term to 0.0
        p.addTerm(-5.0, 2);
        double afterCancelPower2 = Double.NaN;
        ListIterator<Term> itAfterCancel = p.iterator();
        while (itAfterCancel.hasNext()) {
            Term curr = itAfterCancel.next();
            if (curr.getPower() == 2) {
                afterCancelPower2 = curr.getCoefficient();
            }
        }
        assertEqualsDouble(0.0, afterCancelPower2, "Canceling term produces coefficient 0.0");
    }

    private static void testToStringFormatting() {
        System.out.println("--- Testing Polynomial.toString() Delimiters ---");

        Polynomial single = new Polynomial();
        single.addTerm(6.0, 1);
        String singleStr = single.toString();
        assertTrue(!singleStr.startsWith("+") && !singleStr.endsWith("+"),
                "Single-term polynomial has no leading or trailing +: " + singleStr);

        Polynomial multi = new Polynomial();
        multi.addTerm(2.0, 3);
        multi.addTerm(4.0, 1);
        multi.addTerm(1.0, 0);
        String multiStr = multi.toString();
        assertTrue(!multiStr.trim().startsWith("+"), "Multi-term string does not start with +: " + multiStr);
        assertTrue(!multiStr.trim().endsWith("+"), "Multi-term string does not end with +: " + multiStr);
    }

    private static void testPolynomialAddNonMutating() {
        System.out.println("--- Testing Polynomial.add(Polynomial) ---");

        // p1 = 2x^2 + 3x + 1
        Polynomial p1 = new Polynomial();
        p1.addTerm(2.0, 2);
        p1.addTerm(3.0, 1);
        p1.addTerm(1.0, 0);
        String p1Before = p1.toString();

        // p2 = 5x^2 + 4
        Polynomial p2 = new Polynomial();
        p2.addTerm(5.0, 2);
        p2.addTerm(4.0, 0);
        String p2Before = p2.toString();

        Polynomial sum = p1.add(p2);
        assertNotNull(sum, "p1.add(p2) should not return null");

        // Verify inputs were not mutated
        assertEquals(p1Before, p1.toString(), "p1 unchanged after p1.add(p2)");
        assertEquals(p2Before, p2.toString(), "p2 unchanged after p1.add(p2)");

        // Verify combined coefficients: x^2 -> 7.0, x^1 -> 3.0, x^0 -> 5.0
        assertEqualsDouble(7.0, findCoeffForPower(sum, 2), "Sum power 2 coefficient (2 + 5)");
        assertEqualsDouble(3.0, findCoeffForPower(sum, 1), "Sum power 1 coefficient (3)");
        assertEqualsDouble(5.0, findCoeffForPower(sum, 0), "Sum power 0 coefficient (1 + 4)");

        // Adding an empty polynomial
        Polynomial addEmpty = p1.add(new Polynomial());
        assertEqualsDouble(2.0, findCoeffForPower(addEmpty, 2), "Adding empty poly preserves power 2");
        assertEqualsDouble(3.0, findCoeffForPower(addEmpty, 1), "Adding empty poly preserves power 1");
        assertEqualsDouble(1.0, findCoeffForPower(addEmpty, 0), "Adding empty poly preserves power 0");
    }

    private static void testPolynomialMultiplyAndLikePowers() {
        System.out.println("--- Testing Polynomial.multiply(Polynomial) ---");

        // (x + 1) * (x + 1) = x^2 + 2x + 1
        Polynomial xPlus1 = new Polynomial();
        xPlus1.addTerm(1.0, 1);
        xPlus1.addTerm(1.0, 0);
        String beforeFactor = xPlus1.toString();

        Polynomial sq = xPlus1.multiply(xPlus1);
        assertNotNull(sq, "multiply() should not return null");
        assertEquals(beforeFactor, xPlus1.toString(), "multiply() does not mutate operand");

        assertEqualsDouble(1.0, findCoeffForPower(sq, 2), "(x+1)^2 coefficient of x^2");
        assertEqualsDouble(2.0, findCoeffForPower(sq, 1), "(x+1)^2 coefficient of x^1");
        assertEqualsDouble(1.0, findCoeffForPower(sq, 0), "(x+1)^2 coefficient of x^0");

        // Multiplying by an empty polynomial yields empty/zero polynomial
        Polynomial timesEmpty = xPlus1.multiply(new Polynomial());
        assertEquals("0", timesEmpty.toString(), "Multiplying by empty polynomial produces \"0\"");
    }

    private static void testIteratorEdgeCasesAndSafety() {
        System.out.println("--- Testing ListIterator Traversal & Mutation Safety ---");

        Polynomial p = new Polynomial();
        p.addTerm(10.0, 4);
        p.addTerm(20.0, 2);
        p.addTerm(30.0, 0);

        ListIterator<Term> it = p.iterator();
        assertTrue(it.hasNext(), "First element available");
        Term first = it.next();
        assertEqualsInt(4, first.getPower(), "First term power is 4");

        // Stepping backward returns the same term just visited by next()
        assertTrue(it.hasPrevious(), "hasPrevious() true after next()");
        Term prev = it.previous();
        assertEqualsInt(4, prev.getPower(), "previous() immediately after next() returns same term");

        // Step forward again and verify iterator can reach the end without ConcurrentModificationException
        it.next();
        int visited = 1;
        while (it.hasNext()) {
            it.next();
            visited++;
        }
        assertEqualsInt(3, visited, "Full forward pass visits all 3 terms");
    }

    private static void testPascalsTriangleCoefficients() {
        System.out.println("--- Pascal's Triangle Check (Student-Driven) ---");
        // Construct a Polynomial for a chosen row of Pascal's triangle
        // You might want to think about the Binomial Theorem!
    }

    private static double findCoeffForPower(Polynomial poly, int targetPower) {
        ListIterator<Term> it = poly.iterator();
        double total = 0.0;
        boolean found = false;
        while (it.hasNext()) {
            Term t = it.next();
            if (t.getPower() == targetPower) {
                total += t.getCoefficient();
                found = true;
            }
        }
        if (!found) {
            throw new AssertionError("No term found with power " + targetPower + " in " + poly);
        }
        return total;
    }

    private static void testDescendingOrder() {
        System.out.println("--- Testing Descending Degree Order ---");

        Polynomial p = new Polynomial();
        p.addTerm(2.0, 1);
        p.addTerm(5.0, 4);
        p.addTerm(3.0, 0);
        p.addTerm(7.0, 2);

        // If students have a sort method (e.g., sortDescending / sortByDegree), they can
        // invoke it here before asserting order; otherwise this checks current term order.
        assertDescendingOrder(p, "Terms should be in descending order of degree (power)");
    }

    private static void assertDescendingOrder(Polynomial poly, String message) {
        ListIterator<Term> it = poly.iterator();
        boolean hasPrev = false;
        int prevPower = Integer.MAX_VALUE;
        boolean inOrder = true;

        while (it.hasNext()) {
            Term t = it.next();
            int currPower = t.getPower();
            if (hasPrev && currPower > prevPower) {
                inOrder = false;
                break;
            }
            prevPower = currPower;
            hasPrev = true;
        }

        assertTrue(inOrder, message + " | actual=" + poly);
    }

    private static void assertTrue(boolean condition, String message) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + message);
        }
    }

    private static void assertNotNull(Object obj, String message) {
        assertTrue(obj != null, message + " (was null)");
    }

    private static void assertEquals(String expected, String actual, String message) {
        if (expected.equals(actual)) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + message + " | expected=<" + expected + "> actual=<" + actual + ">");
        }
    }

    private static void assertEqualsInt(int expected, int actual, String message) {
        if (expected == actual) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + message + " | expected=" + expected + " actual=" + actual);
        }
    }

    private static void assertEqualsDouble(double expected, double actual, String message) {
        if (Math.abs(expected - actual) < 1e-6) {
            passed++;
        } else {
            failed++;
            System.out.println("FAIL: " + message + " | expected=" + expected + " actual=" + actual);
        }
    }
}
