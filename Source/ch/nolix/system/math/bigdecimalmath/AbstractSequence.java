/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.math.bigdecimalmath;

import java.math.BigDecimal;
import java.util.ArrayList;

import ch.nolix.base.datastructure.pair.Pair;
import ch.nolix.systemapi.math.bigdecimalmath.ISequence;

abstract class AbstractSequence<V> implements ISequence<V> {
  private final ArrayList<Pair<V, BigDecimal>> valuesAndSquaredMagnitudes = new ArrayList<>();

  /**
   * {@inheritDoc}
   */
  @Override
  public final int getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(
    final BigDecimal limit,
    final int maxIterationCount) {
    for (var i = 1; i <= maxIterationCount; i++) {
      if (getSquaredMagnitudeOfValueAtOneBasedIndex(i).compareTo(limit) > 0) {
        return i;
      }
    }

    return -1;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final BigDecimal getSquaredMagnitudeOfValueAtOneBasedIndex(final int oneBasedIndex) {
    calculateValuesAndSquaredMagnitudesToIndex(oneBasedIndex);

    return valuesAndSquaredMagnitudes.get(oneBasedIndex - 1).getStoredElement2();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final V getValueAtOneBasedIndex(final int oneBasedIndex) {
    calculateValuesAndSquaredMagnitudesToIndex(oneBasedIndex);

    return valuesAndSquaredMagnitudes.get(oneBasedIndex - 1).getStoredElement1();
  }

  /**
   * @param value
   * @return the squared magnitude of the given value
   */
  protected abstract BigDecimal calculateSquaredMagnitudeForValue(V value);

  /**
   * @param index
   * @return the value of the current {@link AbstractSequence} at the given index
   */
  protected abstract V calculateValue(int index);

  /**
   * @param index
   * @return the value of the current {@link AbstractSequence} at the given index
   *         for the case that it is calculated
   */
  protected V getValueAtIndexWhenCalculated(final int index) {
    return valuesAndSquaredMagnitudes.get(index - 1).getStoredElement1();
  }

  /**
   * Calculates the values and their squared magnitudes of the current
   * {@link AbstractSequence} up to the given index.
   * 
   * @param index
   */
  private void calculateValuesAndSquaredMagnitudesToIndex(final int index) {
    for (var i = valuesAndSquaredMagnitudes.size() + 1; i <= index; i++) {
      final var value = calculateValue(i);
      final var valueSquaredMagnitude = calculateSquaredMagnitudeForValue(value);

      valuesAndSquaredMagnitudes.add(Pair.withElement1AndElement2(value, valueSquaredMagnitude));
    }
  }
}
