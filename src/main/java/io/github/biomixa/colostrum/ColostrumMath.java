package io.github.biomixa.colostrum;

/**
 * Plain arithmetic for colostrum powder (or any powder supplement): servings, days per jar,
 * IgG per serving and cost per serving / per gram of IgG.
 *
 * <p>No health logic and no defaults hidden in the code: every number comes from the label
 * and the caller. See <a href="https://biomixa.com/blogs/news/how-much-colostrum-per-day">how much
 * colostrum per day</a> for background on serving sizes.</p>
 */
public final class ColostrumMath {

    private ColostrumMath() {
    }

    /**
     * Number of full servings in a jar.
     *
     * @param netWeightGrams net weight printed on the jar, grams
     * @param servingGrams   serving size from the Supplement Facts box, grams
     * @return whole servings (rounded down)
     */
    public static int servingsPerJar(double netWeightGrams, double servingGrams) {
        requirePositive(netWeightGrams, "netWeightGrams");
        requirePositive(servingGrams, "servingGrams");
        return (int) Math.floor(netWeightGrams / servingGrams + 1e-9);
    }

    /**
     * How many full days a jar lasts.
     *
     * @param netWeightGrams net weight, grams
     * @param servingGrams   serving size, grams
     * @param servingsPerDay servings actually taken per day
     * @return whole days (rounded down)
     */
    public static int daysPerJar(double netWeightGrams, double servingGrams, double servingsPerDay) {
        requirePositive(servingsPerDay, "servingsPerDay");
        return (int) Math.floor(netWeightGrams / (servingGrams * servingsPerDay) + 1e-9);
    }

    /**
     * IgG per serving in milligrams when the label gives IgG as a percentage of the powder.
     *
     * @param servingGrams serving size, grams
     * @param igGPercent   IgG content, percent of powder weight (for example 30 for 30 %)
     * @return milligrams of IgG per serving
     */
    public static double igGPerServingMg(double servingGrams, double igGPercent) {
        requirePositive(servingGrams, "servingGrams");
        if (igGPercent < 0 || igGPercent > 100) {
            throw new IllegalArgumentException("igGPercent must be between 0 and 100");
        }
        return servingGrams * 1000.0 * igGPercent / 100.0;
    }

    /**
     * Price of one serving.
     *
     * @param price          price paid for the jar
     * @param netWeightGrams net weight, grams
     * @param servingGrams   serving size, grams
     * @return cost per serving in the same currency as {@code price}
     */
    public static double costPerServing(double price, double netWeightGrams, double servingGrams) {
        requirePositive(price, "price");
        return price / (netWeightGrams / servingGrams);
    }

    /**
     * Price per gram of IgG, handy for comparing two jars with different IgG claims.
     *
     * @param price          price paid for the jar
     * @param netWeightGrams net weight, grams
     * @param igGPercent     IgG content, percent of powder weight
     * @return cost per gram of IgG
     */
    public static double costPerGramIgG(double price, double netWeightGrams, double igGPercent) {
        requirePositive(price, "price");
        requirePositive(netWeightGrams, "netWeightGrams");
        if (igGPercent <= 0 || igGPercent > 100) {
            throw new IllegalArgumentException("igGPercent must be above 0 and at most 100");
        }
        return price / (netWeightGrams * igGPercent / 100.0);
    }

    /**
     * Checks that servings x serving size roughly matches the net weight on the label.
     *
     * @param netWeightGrams  net weight, grams
     * @param servingGrams    serving size, grams
     * @param labelServings   "servings per container" printed on the label
     * @param tolerancePercent allowed mismatch, percent (5 is a reasonable start)
     * @return true when the label numbers agree within the tolerance
     */
    public static boolean labelAddsUp(double netWeightGrams, double servingGrams, int labelServings,
                                      double tolerancePercent) {
        double implied = servingGrams * labelServings;
        return Math.abs(implied - netWeightGrams) / netWeightGrams * 100.0 <= tolerancePercent;
    }

    private static void requirePositive(double v, String name) {
        if (!(v > 0)) {
            throw new IllegalArgumentException(name + " must be positive");
        }
    }
}
