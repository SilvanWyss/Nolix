/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.math.stochastic;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractStatisticalModel {
  private final int backStepCount;

  private final double[] inputValues;

  private final LinkedList<Double> forecasts = LinkedList.createEmpty();

  /**
   * Creates a new {@link AbstractStatisticalModel} with the given
   * backStepsCount and inputValues.
   * 
   * @param backStepsCount
   * @param inputValues
   */
  protected AbstractStatisticalModel(final int backStepsCount, final double[] inputValues) {
    Validator.assertThat(inputValues).thatIsNamed("input values").isNotEmpty();
    Validator.assertThat(backStepsCount).thatIsNamed("back step count").isBetween(1, inputValues.length);

    this.backStepCount = backStepsCount;
    this.inputValues = inputValues.clone();
  }

  /**
   * @return the number of back steps of the current
   *         {@link AbstractStatisticalModel}
   */
  public final int getBackStepsCount() {
    return backStepCount;
  }

  /**
   * @param index
   * @return the forecast of the current {@link AbstractStatisticalModel} for the
   *         given index
   */
  public final double getForecast(final int index) {
    Validator.assertThat(index).thatIsNamed("index").isPositive();

    while (forecasts.getCount() < index) {
      forecasts.addAtEnd(calculateNextValue());
    }

    return forecasts.getStoredAtOneBasedIndex(index);
  }

  /**
   * @return the number of input values of the current
   *         {@link AbstractStatisticalModel}
   */
  public final int getInputValuesCount() {
    return inputValues.length;
  }

  /**
   * @return the next value of the current {@link AbstractStatisticalModel}
   */
  protected abstract double calculateNextValue();

  /**
   * @return the index of the next value of the current
   *         {@link AbstractStatisticalModel}
   */
  protected final int getIndexOfNextValue() {
    return getInputValuesCount() + forecasts.getCount() + 1;
  }

  /**
   * @param index
   * @return the value at the given index from the back of the current
   *         {@link AbstractStatisticalModel}
   * @throws RuntimeException if the given index is not positive or bigger than
   *                          the number of values of the current
   *                          {@link AbstractStatisticalModel}
   */
  protected final double getValueFromBack(final int index) {
    Validator.assertThat(index).thatIsNamed(LowerCaseVariableNameCatalog.INDEX).isPositive();

    Validator
      .assertThat(index)
      .thatIsNamed(LowerCaseVariableNameCatalog.INDEX)
      .isNotBiggerThan(inputValues.length + forecasts.getCount());

    if (index > forecasts.getCount()) {
      return inputValues[getInputValuesCount() + forecasts.getCount() - index];
    }

    return forecasts.getStoredAtOneBasedIndex(forecasts.getCount() - index + 1);
  }
}
