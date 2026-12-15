/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.arraylist;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.math.number.IntCatalog;

/**
 * Of the {@link ArrayListCapacityCalculator} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class ArrayListCapacityCalculator {
  /**
   * Prevents that an instance of the {@link ArrayListCapacityCalculator} can be
   * created.
   */
  private ArrayListCapacityCalculator() {
  }

  /**
   * @param currentCapacity
   * @param requiredCapacity
   * @return true if an array list with the given currentCapacity needs to grow to
   *         reach the given requiredCapacity, false otherwise
   */
  public static boolean arrayListNeedsToGrowForRequiredCapacity(final int currentCapacity, final int requiredCapacity) {
    return requiredCapacity > currentCapacity;
  }

  /**
   * @param currentCapacity
   * @param requiredCapacity
   * @return the target capacity for an array list with the given currentCapacity
   *         and the given requiredCapacity
   * @throws RuntimeException if the given currentCapacity is negative
   * @throws RuntimeException if the given requiredCapacity is negative
   */
  public static int calculateTargetCapacityForCurrentCapacityAndRequiredCapacity(
    final int currentCapacity,
    final int requiredCapacity) {
    Validator.assertThat(currentCapacity).thatIsNamed("actial capacity").isNotNegative();
    Validator.assertThat(requiredCapacity).thatIsNamed("required capacity").isNotNegative();

    if (currentCapacity == requiredCapacity) {
      return currentCapacity;
    }

    if (currentCapacity > requiredCapacity) {
      if (currentCapacity / 3 > requiredCapacity) {
        return 2 * requiredCapacity;
      }

      return currentCapacity;
    }

    if (requiredCapacity > IntCatalog.BILLION) {
      return Integer.MAX_VALUE;
    }

    return getMax(requiredCapacity, 2 * currentCapacity);
  }

  /**
   * @param value1
   * @param value2
   * @return the bigger value of the given value1 and value2
   */
  private static int getMax(final int value1, final int value2) {
    if (value1 > value2) {
      return value1;
    }

    return value2;
  }
}
