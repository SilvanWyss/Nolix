/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.datastructure.matrix;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.matrix.MutableMatrix;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.basetest.datastructure.extendediterable.ExtendedIterableTest;

/**
 * @author Silvan Wyss
 */
final class MutableMatrixTest extends ExtendedIterableTest {
  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  protected <E> ExtendedIterable<E> createContainerWithElements(E... elements) {
    final MutableMatrix<E> matrix = MutableMatrix.createEmpty();

    matrix.addRow(elements);

    return matrix;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected <E> ExtendedIterable<E> createEmptyContainerForType(final Class<E> type) {
    return MutableMatrix.createEmpty();
  }

  @Test
  void testCase_addColumn() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();

    // execute
    matrix.addColumn("apple", "banana", "cerish");

    // verify
    assertThat(matrix.getRowCount()).isEqualTo(3);
    assertThat(matrix.getColumnCount()).isEqualTo(1);
    assertThat(matrix.getColumn(1).toString()).isEqualTo("apple,banana,cerish");
  }

  @Test
  void testCase_addRow() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();

    // execute
    matrix.addRow("apple", "banana", "cerish");

    // verify
    assertThat(matrix.getRowCount()).isEqualTo(1);
    assertThat(matrix.getColumnCount()).isEqualTo(3);
    assertThat(matrix.getRow(1).toString()).isEqualTo("apple,banana,cerish");
  }

  @Test
  void testCase_getColumn() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "baboon", "elephant");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var column1 = matrix.getColumn(1);
    final var column2 = matrix.getColumn(2);
    final var column3 = matrix.getColumn(3);

    // verify
    assertThat(column1.getCount()).isEqualTo(3);
    assertThat(column1.toString()).isEqualTo("apple,antelope,flower");
    assertThat(column2.getCount()).isEqualTo(3);
    assertThat(column2.toString()).isEqualTo("banana,baboon,tree");
    assertThat(column3.getCount()).isEqualTo(3);
    assertThat(column3.toString()).isEqualTo("cerish,elephant,palm");
  }

  @Test
  void testCase_getCopy() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "baboon", "elephant");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var copy = matrix.getCopy();

    // verify
    assertThat(copy.getColumnCount()).isEqualTo(3);
    assertThat(copy.getRowCount()).isEqualTo(3);
    assertThat(copy.getRow(1).toString()).isEqualTo("apple,banana,cerish");
    assertThat(copy.getRow(2).toString()).isEqualTo("antelope,baboon,elephant");
    assertThat(copy.getRow(3).toString()).isEqualTo("flower,tree,palm");
  }

  @Test
  void testCase_getIndexOf() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "baboon", "elephante");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var index1 = matrix.getIndexOf(1, 1);
    final var index2 = matrix.getIndexOf(1, 2);
    final var index3 = matrix.getIndexOf(1, 3);
    final var index4 = matrix.getIndexOf(2, 1);
    final var index5 = matrix.getIndexOf(2, 2);
    final var index6 = matrix.getIndexOf(2, 3);
    final var index7 = matrix.getIndexOf(3, 1);
    final var index8 = matrix.getIndexOf(3, 2);
    final var index9 = matrix.getIndexOf(3, 3);

    // verify
    assertThat(index1).isEqualTo(1);
    assertThat(index2).isEqualTo(2);
    assertThat(index3).isEqualTo(3);
    assertThat(index4).isEqualTo(4);
    assertThat(index5).isEqualTo(5);
    assertThat(index6).isEqualTo(6);
    assertThat(index7).isEqualTo(7);
    assertThat(index8).isEqualTo(8);
    assertThat(index9).isEqualTo(9);
  }

  @Test
  void testCase_getRow() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "baboon", "elephant");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var row1 = matrix.getRow(1);
    final var row2 = matrix.getRow(2);
    final var row3 = matrix.getRow(3);

    // verify
    assertThat(row1.getCount()).isEqualTo(3);
    assertThat(row1.toString()).isEqualTo("apple,banana,cerish");
    assertThat(row2.getCount()).isEqualTo(3);
    assertThat(row2.toString()).isEqualTo("antelope,baboon,elephant");
    assertThat(row3.getCount()).isEqualTo(3);
    assertThat(row3.toString()).isEqualTo("flower,tree,palm");
  }

  @Test
  void testCase_toLeftRotatedMatrix() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "baboon", "elephant");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var leftRotatedMatrix = matrix.toLeftRotatedMatrix();

    // verify
    assertThat(leftRotatedMatrix.getRowCount()).isEqualTo(3);
    assertThat(leftRotatedMatrix.getColumnCount()).isEqualTo(3);
    assertThat(leftRotatedMatrix.getRow(1).toString()).isEqualTo("cerish,elephant,palm");
    assertThat(leftRotatedMatrix.getRow(2).toString()).isEqualTo("banana,baboon,tree");
    assertThat(leftRotatedMatrix.getRow(3).toString()).isEqualTo("apple,antelope,flower");
  }

  @Test
  void testCase_toRightRotatedMatrix() {
    // setup
    final MutableMatrix<String> matrix = MutableMatrix.createEmpty();
    matrix.addRow("apple", "banana", "cerish");
    matrix.addRow("antelope", "elephant", "baboon");
    matrix.addRow("flower", "tree", "palm");

    // execute
    final var rightRotatedMatrix = matrix.toRightRotatedMatrix();

    // verify
    assertThat(rightRotatedMatrix.getRowCount()).isEqualTo(3);
    assertThat(rightRotatedMatrix.getColumnCount()).isEqualTo(3);
    assertThat(rightRotatedMatrix.getRow(1).toString()).isEqualTo("flower,antelope,apple");
    assertThat(rightRotatedMatrix.getRow(2).toString()).isEqualTo("tree,elephant,banana");
    assertThat(rightRotatedMatrix.getRow(3).toString()).isEqualTo("palm,baboon,cerish");
  }
}
