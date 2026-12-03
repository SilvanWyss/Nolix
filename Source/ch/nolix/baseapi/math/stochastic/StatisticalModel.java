/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.stochastic;

/**
 * @author Silvan Wyss
 */
public interface StatisticalModel {
  /**
   * @return the number of back steps of the current
   *         {@link StatisticalModel}
   */
  int getBackStepsCount();

  /**
   * @param index
   * @return the forecast of the current {@link StatisticalModel} for the
   *         given index
   */
  double getForecast(int index);

  /**
   * @return the number of input values of the current
   *         {@link StatisticalModel}
   */
  int getInputValuesCount();
}
