/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.datastructure.matrix;

import java.util.function.Function;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;
import ch.nolix.baseapi.generalstate.statemutation.Clearable;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of a {@link IMatrix}.
 */
public interface IMatrix<E> extends Clearable, ExtendedIterable<E> {
  /**
   * Adds a new column to the current {@link IMatrix} with the given
   * elements. The complexity of this implementation is O(m + n) if:
   * 
   * -The current {@link IMatrix} contains m elements.
   * 
   * -n elements are given.
   * 
   * @param elements
   * @return the current {@link IMatrix}
   * @throws RuntimeException         if the given elements is null
   * @throws RuntimeException         if one of the given elements is null
   * @throws UnequalArgumentException if the current {@link IMatrix} is not
   *                                  empty or not as many elements are given as
   *                                  the number of rows of the current
   *                                  {@link IMatrix}
   */
  @SuppressWarnings("unchecked")
  IMatrix<E> addColumn(E... elements);

  /**
   * Adds a new column to the current {@link IMatrix} with the given
   * elements. The complexity of this implementation is O(m + n) if: -The current
   * {@link IMatrix} contains m elements. -n elements are given.
   * 
   * @param elements
   * @return the current {@link IMatrix}
   * @throws RuntimeException         if the given elements is null
   * @throws RuntimeException         if one of the given elements is null
   * @throws UnequalArgumentException if the current {@link IMatrix} is not
   *                                  empty and if not as many elements are given
   *                                  as the number of rows of the current
   *                                  {@link IMatrix}
   */
  IMatrix<E> addColumn(Iterable<E> elements);

  /**
   * Adds a new row to the current {@link IMatrix} with the given elements.
   * The complexity of this implementation is O(m + n) if: -The current
   * {@link IMatrix} contains m rows. -n elements are given.
   * 
   * @param elements
   * @return the current {@link IMatrix}
   * @throws RuntimeException         if the given elements is null
   * @throws RuntimeException         if one of the given elements is null
   * @throws UnequalArgumentException the current {@link IMatrix} is not
   *                                  empty and if not as many elements are given
   *                                  as the number of columns of the current
   *                                  {@link IMatrix}
   */
  @SuppressWarnings("unchecked")
  IMatrix<E> addRow(E... elements);

  /**
   * Adds a new row to the current {@link IMatrix} with the given elements.
   * The complexity of this implementation is O(m + n) if: -The current
   * {@link IMatrix} contains m rows. -n elements are given.
   * 
   * @param elements
   * @return the current {@link IMatrix}
   * @throws RuntimeException         if the given elements is null
   * @throws RuntimeException         if one of the given elements is null
   * @throws UnequalArgumentException the current {@link IMatrix} is not
   *                                  empty and if not as many elements are given
   *                                  as the number of columns of the current
   *                                  {@link IMatrix}
   */
  IMatrix<E> addRow(Iterable<E> elements);

  /**
   * @param oneBasedColumnIndex
   * @return the column of the current {@link IMatrix} at the given
   *         oneBasedColumnIndex
   * @throws RuntimeException if the given oneBasedColumnIndex is not positive or
   *                          bigger than the number of the columns of the current
   *                          {@link IMatrix}
   */
  IMatrixColumn<E> getColumn(int oneBasedColumnIndex);

  /**
   * @return the number of columns of the current {@link IMatrix}
   */
  int getColumnCount();

  /**
   * @param index
   * @return the index of the column of the element of the current
   *         {@link IMatrix} at the given index
   * @throws RuntimeException if the given index is not positive
   * @throws RuntimeException if the given index is bigger than the number of
   *                          elements of the current {@link IMatrix}
   */
  int getColumnIndexOf(int index);

  /**
   * @return the columns of the current {@link IMatrix}
   */
  ExtendedIterable<IMatrixColumn<E>> getColumns();

  /**
   * The time complexity of this implementation is O(m * n) if: -This matrix
   * contains m rows. -This matrix contains n columns.
   * 
   * @return a new {@link IMatrix} with the elements of the current
   *         {@link IMatrix}
   */
  IMatrix<E> getCopy();

  /**
   * @param rowIndex
   * @param columnIndex
   * @return the index of the element of the current {@link IMatrix} at the
   *         given row index and column index
   * @throws RuntimeException if the given row index is not positive
   * @throws RuntimeException if the given row index is bigger than the number of
   *                          rows of the current {@link IMatrix}
   * @throws RuntimeException if the given column index is not positive
   * @throws RuntimeException if the given column index is bigger than the number
   *                          of columns of the current {@link IMatrix}
   */
  int getIndexOf(int rowIndex, int columnIndex);

  /**
   * @param oneBasedRowIndex
   * @return the row of the current {@link IMatrix} at the given
   *         oneBasedRowIndex
   * @throws RuntimeException if the given oneBasedRowIndex is not positive or
   *                          bigger than the number of rows of the current
   *                          {@link IMatrix}
   */
  IMatrixRow<E> getRow(int oneBasedRowIndex);

  /**
   * @return the number of rows of the current {@link IMatrix}
   */
  int getRowCount();

  /**
   * @param index
   * @return the index of the row of the element of the current
   *         {@link IMatrix} at the given index
   * @throws RuntimeException if the given index is not positive
   * @throws RuntimeException if the given index is bigger than the number of
   *                          elements of the current {@link IMatrix}
   */
  int getRowIndexOf(int index);

  /**
   * @return the rows of the current {@link IMatrix}
   */
  ExtendedIterable<IMatrixRow<E>> getRows();

  /**
   * @param oneBasedRowIndex
   * @param oneBasedColumnIndex
   * @return the element at the given oneBasedRowIndex and oneBasedColumnIndex of
   *         the current {@link IMatrix}
   * @throws RuntimeException if the current {@link IMatrix} does not contain an
   *                          element at the given oneBasedRowIndex and
   *                          oneBasedColumnIndex
   */
  E getStoredAtOneBasedRowIndexAndColumnIndex(int oneBasedRowIndex, int oneBasedColumnIndex);

  /**
   * Sets the given element to the current {@link IMatrix} at the given
   * index. The complexity of this implementation is O(1).
   * 
   * @param index
   * @param element
   * @throws RuntimeException if the given index is not positive
   * @throws RuntimeException if the given index is bigger than the number of
   *                          elements of the current {@link IMatrix}
   * @throws RuntimeException if the given element is null
   */
  void setAt(int index, E element);

  /**
   * Sets the given element at the given oneBasedRowIndex and oneBasedColumnIndex
   * of the current {@link IMatrix}.
   * 
   * @param oneBasedRowIndex
   * @param oneBasedColumnIndex
   * @param element
   * @throws RuntimeException if the current {@link IMatrix} does not have a
   *                          position at the given oneBasedRowIndex and
   *                          oneBasedColumnIndex
   */
  void setAtOneBasedRowIndexAndColumnIndex(int oneBasedRowIndex, int oneBasedColumnIndex, E element);

  /**
   * The time complexity of this implementation is O(n) if the current
   * {@link IMatrix} contains n elements.
   * 
   * @return a new left rotated {@link IMatrix} of the current
   *         {@link IMatrix}
   */
  IMatrix<E> toLeftRotatedMatrix();

  /**
   * The time complexity of this implementation is O(n) if: -This matrix contains
   * n elements. -The given transformer has a complexity of O(1).
   * 
   * @param transformer
   * @param <O>         the type of the elements the given transformer returns
   * @return a new matrix with the elements the given transformer transforms of
   *         the elements of the current {@link IMatrix}
   */
  <O> IMatrix<O> toMatrix(Function<E, O> transformer);

  /**
   * The time complexity of this implementation is O(n) if the current
   * {@link IMatrix} contains n elements.
   * 
   * @return a new right rotated {@link IMatrix} of the current
   *         {@link IMatrix}
   */
  IMatrix<E> toRightRotatedMatrix();
}
