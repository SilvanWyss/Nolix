/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.number;

/**
 * @author Silvan Wyss
 */
public final class ComparisonThresholdCatalog {
  public static final double COMMON_DOUBLE_COMPARISON_THRESHOLD = 0.000_001; //10E^6

  public static final float COMMON_FLOAT_COMPARISON_THRESHOLD = 0.001F; //10E-3

  /**
   * Prevents that an instance of the {@link ComparisonThresholdCatalog} can be
   * created.
   */
  private ComparisonThresholdCatalog() {
  }
}
