/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.foundation.math;

import ch.nolix.baseapi.math.number.ComparisonThresholdCatalog;

/**
 * @author Silvan Wyss
 */
public final class NumberComparator {
  /**
   * Prevents that an instance of the {@link NumberComparator} can be created.
   */
  private NumberComparator() {
  }

  /**
   * @param value1
   * @param value2
   * @return true if the given value1 and value2 are equal, false otherwise
   */
  public static boolean areEqual(final double value1, final double value2) {
    if (value1 < value2) {
      return (value2 - value1) < ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD;
    }

    return (value1 - value2) < ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD;
  }

  /**
   * @param value
   * @return true if the given value is 1.0, false otherwise
   */
  public static boolean isOne(final double value) {
    return //
    value > 1 - ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD
    && value < 1 + ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD;
  }

  /**
   * @param value
   * @return true if the given value is 0.0, false otherwise
   */
  public static boolean isZero(final double value) {
    return //
    value > -ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD
    && value < ComparisonThresholdCatalog.COMMON_DOUBLE_COMPARISON_THRESHOLD;
  }
}
