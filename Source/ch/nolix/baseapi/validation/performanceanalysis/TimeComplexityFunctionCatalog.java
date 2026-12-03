/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.performanceanalysis;

import java.util.function.LongToDoubleFunction;

/**
 * @author Silvan Wyss
 */
public final class TimeComplexityFunctionCatalog {
  public static final LongToDoubleFunction CONSTANT = _ -> 1.0;

  public static final LongToDoubleFunction LOGARITHM = Math::log;

  public static final LongToDoubleFunction LINEAR = n -> n;

  public static final LongToDoubleFunction QUADRATIC = n -> n * n;

  public static final LongToDoubleFunction CUBIC = n -> n * n * n;

  /**
   * Prevents that an instance of the {@link TimeComplexityFunctionCatalog} can be
   * created.
   */
  private TimeComplexityFunctionCatalog() {
  }
}
