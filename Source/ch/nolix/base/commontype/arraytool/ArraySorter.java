/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.commontype.arraytool;

import java.util.function.Function;

/**
 * Of the {@link ArraySorter} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class ArraySorter {
  /**
   * Prevents that an instance of the {@link ArraySorter} can be created.
   */
  private ArraySorter() {
  }

  /**
   * Sorts the given array by the {@link Comparable}s the given comparableMapper
   * maps from the elements of the given array.
   * 
   * @param array
   * @param comparableMapper
   * @param <E>              the type of the elements of the given array
   * @param <C>              the type of the {@link Comparable}s the given
   *                         comparableMapper maps
   */
  public static <E, C extends Comparable<C>> void sortArray(final E[] array, final Function<E, C> comparableMapper) {
    final int length = array.length;
    final var zeroBasedEndIndex = length - 1;
    final var comparableArray = createComparableArray(array, length, comparableMapper);

    @SuppressWarnings("unchecked")
    final var workElementArray = (E[]) new Object[length];

    @SuppressWarnings("unchecked")
    final var workComparableArray = (C[]) new Comparable[length];

    sortSection(array, comparableArray, 0, zeroBasedEndIndex, workElementArray, workComparableArray);
  }

  /**
   * @param array
   * @param oneBasedEndIndex
   * @param comparableMapper
   * @param <E>              the type of the elements of the given array
   * @param <C>              the type of the comparables the given
   *                         comparableMapper maps
   * @return a new array with the comparables of the elements of the given array
   *         until the given oneBasedEndIndex
   */
  private static <E, C extends Comparable<C>> C[] createComparableArray(
    final E[] array,
    final int oneBasedEndIndex,
    final Function<E, C> comparableMapper) {
    @SuppressWarnings("unchecked")
    final var comparableArray = (C[]) new Comparable[oneBasedEndIndex];

    for (var i = 0; i < oneBasedEndIndex; i++) {
      comparableArray[i] = comparableMapper.apply(array[i]);
    }

    return comparableArray;
  }

  /**
   * Sorts the section of the given elementArray and the given comparableArray
   * from the given zeroBasedBeginIndex to the given zeroBasedEndIndex.
   * 
   * @param elementArray
   * @param comparableArray
   * @param zeroBasedBeginIndex
   * @param zeroBasedEndIndex
   * @param workElementArray
   * @param workComparableArray
   * @param <E>                 the type of the elements of the given elementArray
   * @param <C>                 the type of the comparables of the given
   *                            comparableArray
   */
  private static <E, C extends Comparable<C>> void sortSection(
    final E[] elementArray,
    final C[] comparableArray,
    final int zeroBasedBeginIndex,
    final int zeroBasedEndIndex,
    final E[] workElementArray,
    final C[] workComparableArray) {
    final var elementToProcessCount = zeroBasedEndIndex - zeroBasedBeginIndex + 1;

    switch (elementToProcessCount) {
      case 0, 1:
        break;
      case 2:
        if (comparableArray[zeroBasedBeginIndex].compareTo(comparableArray[zeroBasedEndIndex]) > 0) {
          swapElements(elementArray, zeroBasedBeginIndex, zeroBasedEndIndex);
          swapElements(comparableArray, zeroBasedBeginIndex, zeroBasedEndIndex);
        }

        break;
      default: // NOSONAR: The implementation of the case is as simple as possible.
        sortSectionWhenContainsMoreThanTwoElements(
          elementArray,
          comparableArray,
          zeroBasedBeginIndex,
          zeroBasedEndIndex,
          workElementArray,
          workComparableArray);
    }
  }

  /**
   * Swaps the elements at the given zeroBasedBeginIndex and the given
   * zeroBasedEndIndex of the given array.
   * 
   * @param array
   * @param zeroBasedBeginIndex
   * @param zeroBasedEndIndex
   */
  private static void swapElements(final Object[] array, final int zeroBasedBeginIndex,
    final int zeroBasedEndIndex) {
    final var leftElement = array[zeroBasedBeginIndex];

    array[zeroBasedBeginIndex] = array[zeroBasedEndIndex];
    array[zeroBasedEndIndex] = leftElement;
  }

  /**
   * Sorts the section of the given elementArray and the given comparableArray
   * from the given zeroBasedBeginIndex to the given zeroBasedEndIndex for the
   * case that the section contains more than two elements.
   * 
   * @param elementArray
   * @param comparableArray
   * @param zeroBasedBeginIndex
   * @param zeroBasedEndIndex
   * @param workElementArray
   * @param workComparableArray
   * @param <E>                 the type of the elements of the given elementArray
   * @param <C>                 the type of the comparables of the given
   *                            comparableArray
   */
  private static <E, C extends Comparable<C>> void sortSectionWhenContainsMoreThanTwoElements(
    final E[] elementArray,
    final C[] comparableArray,
    final int zeroBasedBeginIndex,
    final int zeroBasedEndIndex,
    final E[] workElementArray,
    final C[] workComparableArray) {
    final var elementToProcessCount = zeroBasedEndIndex - zeroBasedBeginIndex + 1;
    final var leftSectionZeroBasedEndIndex = zeroBasedBeginIndex + (elementToProcessCount / 2);
    final var rightSectionZeroBasedStartIndex = leftSectionZeroBasedEndIndex + 1;

    sortSection(
      elementArray,
      comparableArray,
      zeroBasedBeginIndex,
      leftSectionZeroBasedEndIndex,
      workElementArray,
      workComparableArray);

    sortSection(
      elementArray,
      comparableArray,
      rightSectionZeroBasedStartIndex,
      zeroBasedEndIndex,
      workElementArray,
      workComparableArray);

    mergeSortedSections(
      elementArray,
      comparableArray,
      zeroBasedBeginIndex,
      leftSectionZeroBasedEndIndex,
      zeroBasedEndIndex,
      workElementArray,
      workComparableArray);
  }

  /**
   * Merges the sorted left section and the sorted right section of the given
   * elementsArray and the given comparablesArray.
   * 
   * @param elementsArray
   * @param comparablesArray
   * @param leftSectionStartIndex
   * @param leftSectionEndIndex
   * @param rightSectionEndIndex
   * @param elementsWorkArray
   * @param comparablesWorkArray
   * @param <E>                   the type of the elements of the given
   *                              elementsArray
   * @param <C>                   the type of the comparables of the given
   *                              comparablesArray
   */
  private static <E, C extends Comparable<C>> void mergeSortedSections(
    final E[] elementsArray,
    final C[] comparablesArray,
    final int leftSectionStartIndex,
    final int leftSectionEndIndex,
    final int rightSectionEndIndex,
    final E[] elementsWorkArray,
    final C[] comparablesWorkArray) {
    final var elementsToProcessCount = rightSectionEndIndex - leftSectionStartIndex + 1;
    var movedElements = false;
    var leftSectionIndex = leftSectionStartIndex;
    var rightSectionIndex = leftSectionEndIndex + 1;
    var index = 0;

    while (leftSectionIndex <= leftSectionEndIndex && rightSectionIndex <= rightSectionEndIndex) {
      if (comparablesArray[leftSectionIndex].compareTo(comparablesArray[rightSectionIndex]) > 0) {
        elementsWorkArray[index] = elementsArray[rightSectionIndex];
        comparablesWorkArray[index] = comparablesArray[rightSectionIndex];
        rightSectionIndex++;
        movedElements = true;
      } else {
        elementsWorkArray[index] = elementsArray[leftSectionIndex];
        comparablesWorkArray[index] = comparablesArray[leftSectionIndex];
        leftSectionIndex++;
      }

      index++;
    }

    if (movedElements) {
      for (var i = index; i < elementsToProcessCount; i++) {
        elementsWorkArray[i] = elementsArray[leftSectionIndex];
        comparablesWorkArray[i] = comparablesArray[leftSectionIndex];
        leftSectionIndex++;
      }

      System.arraycopy(elementsWorkArray, 0, elementsArray, leftSectionStartIndex, elementsToProcessCount);
      System.arraycopy(comparablesWorkArray, 0, comparablesArray, leftSectionStartIndex, elementsToProcessCount);
    }
  }
}
