/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.math.algebra;

import java.util.Arrays;

import ch.nolix.base.foundation.math.NumberComparator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.math.algebra.IVector;

/**
 * A {@link Vector} is not mutable.
 * 
 * @author Silvan Wyss
 */
public final class Vector implements IVector {
  public static final Vector EMPTY_VECTOR = new Vector();

  private final double[] values;

  /**
   * Creates a new empty {@link Vector}.
   */
  private Vector() {
    values = new double[0];
  }

  /**
   * Creates a new {@link Vector} with the given values.
   * 
   * @param values
   * @throws RuntimeException if the given values is null
   */
  private Vector(final double[] values) {
    this.values = Arrays.copyOf(values, values.length);
  }

  /**
   * @param values
   * @return a new {@link Vector} with the given values
   */
  public static Vector fromArray(final double[] values) {
    return new Vector(values);
  }

  /**
   * @param values
   * @return a new {@link Vector} with the given values
   * @throws RuntimeException if the given values is null
   */
  public static Vector withValues(final double... values) {
    return new Vector(values);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean equals(final Object object) {
    return object instanceof final Vector vector && equalsVector(vector);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getEuclidNorm() {
    var sum = 0.0;
    for (final var v : values) {
      sum += Math.pow(v, 2);
    }

    return Math.sqrt(sum);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getManhattanNorm() {
    var manhattanNorm = 0.0;

    for (final var v : values) {
      manhattanNorm += Math.abs(v);
    }

    return manhattanNorm;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IVector getProduct(final double factor) {
    final var size = getSize();
    final var productValues = new double[size];

    for (var i = 0; i < size; i++) {
      productValues[i] = factor * values[i];
    }

    return new Vector(productValues);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getSize() {
    return values.length;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IVector getSum(final IVector vector) {
    if (!vector.hasSameSizeAs(this)) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        vector,
        "does not have the same size (which is "
        + vector.getSize()
        + ") as the current Vector (which has the size "
        + getSize()
        + ")");
    }

    final var size = getSize();
    final var vectorValues = vector.toArray();
    final var sumValues = new double[size];

    for (var i = 0; i < size; i++) {
      sumValues[i] = values[i] + vectorValues[i];
    }

    return new Vector(sumValues);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double getValueAtOneBasedIndex(final int oneBasedIndex) {
    Validator.assertThat(oneBasedIndex).thatIsNamed("1-based index").isBetween(1, getSize());

    return values[oneBasedIndex - 1];
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int hashCode() {
    return toString().hashCode();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasSameSizeAs(final IVector vector) {
    return getSize() == vector.getSize();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public double[] toArray() {
    return Arrays.copyOf(values, values.length);
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    final var stringBuilder = new StringBuilder();

    stringBuilder.append("(");

    for (var i = 0; i < values.length; i++) {
      if (i > 0) {
        stringBuilder.append(",");
      }

      stringBuilder.append(values[i]);
    }

    stringBuilder.append(")");

    return stringBuilder.toString();
  }

  /**
   * @param vector
   * @return true if the current {@link Vector} can equal the given vector because
   *         of the size
   */
  private boolean canEqualVectorBecauseOfSize(final Vector vector) {
    return //
    vector != null
    && getSize() == vector.getSize();
  }

  /**
   * @param vector
   * @return true if the current {@link Vector} equals the given vector, false
   *         otherwise
   */
  private boolean equalsVector(final Vector vector) {
    if (!canEqualVectorBecauseOfSize(vector)) {
      return false;
    }

    final var size = getSize();

    for (var i = 0; i < size; i++) {
      if (!NumberComparator.areEqual(values[i], vector.values[i])) {
        return false;
      }
    }

    return true;
  }
}
