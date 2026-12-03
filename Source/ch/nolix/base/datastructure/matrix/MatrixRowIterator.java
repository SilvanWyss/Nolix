/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.matrix;

import java.util.NoSuchElementException;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.copyableiterator.CopyableIterator;
import ch.nolix.baseapi.datastructure.matrix.IMatrixRow;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

final class MatrixRowIterator<E> implements CopyableIterator<E> {
  private final IMatrixRow<E> parentMatrixRow;

  private int nextElementOneBasedColumnIndex;

  /**
   * Creates a new {@link MatrixRowIterator} with the given parentMatrixRow.
   * 
   * @param parentMatrixRow
   */
  private MatrixRowIterator(final IMatrixRow<E> parentMatrixRow) {
    Validator.assertThat(parentMatrixRow).thatIsNamed("parent MatrixRow").isNotNull();

    this.parentMatrixRow = parentMatrixRow;
    nextElementOneBasedColumnIndex = 1;
  }

  /**
   * Creates a new {@link MatrixRowIterator} with the given parentMatrixRow and
   * nextElementOneBasedColumnIndex.
   * 
   * @param parentMatrixRow
   * @param nextElementOneBasedColumnIndex
   */
  private MatrixRowIterator(final IMatrixRow<E> parentMatrixRow, final int nextElementOneBasedColumnIndex) {
    Validator.assertThat(parentMatrixRow).thatIsNamed("parent MatrixRow").isNotNull();

    Validator
      .assertThat(nextElementOneBasedColumnIndex)
      .thatIsNamed("next element 1-based column index")
      .isPositive();

    this.parentMatrixRow = parentMatrixRow;
    this.nextElementOneBasedColumnIndex = nextElementOneBasedColumnIndex;
  }

  /**
   * @param matrixRow
   * @param <T>       the type of the elements of the given matrixRow
   * @return a new {@link MatrixRowIterator} for the given matrixRow
   */
  public static <T> MatrixRowIterator<T> forMatrixRow(final MatrixRow<T> matrixRow) {
    return new MatrixRowIterator<>(matrixRow);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public CopyableIterator<E> getCopy() {
    return new MatrixRowIterator<>(parentMatrixRow, nextElementOneBasedColumnIndex);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasNext() {
    return nextElementOneBasedColumnIndex <= parentMatrixRow.getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E next() {
    assertHasNext();

    return nextWhenHasNext();
  }

  /**
   * @throws NoSuchElementException if the current {@link MatrixRowIterator}
   *                                does not have a next element
   */
  private void assertHasNext() throws NoSuchElementException {
    if (!hasNext()) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.NEXT_ELEMENT)
        .toNoSuchElementException();
    }
  }

  /**
   * @return the next element of the current {@link MatrixRowIterator} for the
   *         case that the current {@link MatrixRowIterator} has a next element
   */
  private E nextWhenHasNext() {
    final var element = parentMatrixRow.getStoredAtOneBasedIndex(nextElementOneBasedColumnIndex);

    nextElementOneBasedColumnIndex++;

    return element;
  }
}
