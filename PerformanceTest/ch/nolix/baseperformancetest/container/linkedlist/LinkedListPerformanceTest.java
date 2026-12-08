/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseperformancetest.container.linkedlist;

import static ch.nolix.base.validation.validator.PerformanceValidator.assertThatOnAnObjectFrom;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;

/**
 * @author Silvan Wyss
 */
final class LinkedListPerformanceTest {
  @Test
  void testCase_addAtBegin() {
    assertThatOnAnObjectFrom(this::createLinkedList).running(ll -> ll.addAtBegin(66))
      .hasConstantOrLowerTimeComplexity();
  }

  @Test
  void testCase_addAtEnd() {
    assertThatOnAnObjectFrom(this::createLinkedList).running(ll -> ll.addAtEnd(66)).hasConstantOrLowerTimeComplexity();
  }

  @Test
  void testCase_getCount() {
    assertThatOnAnObjectFrom(this::createLinkedList).running(ExtendedIterable::getCount)
      .hasConstantOrLowerTimeComplexity();
  }

  @Test
  void testCase_getMax() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.getMax(FunctionService::getSelf))
      .hasLinearOrLowerTimeComplexity();
  }

  @Test
  void testCase_getMedian() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.getMedian(FunctionService::getSelf))
      .hasQuadraticOrLowerTimeComplexity();
  }

  @Test
  void testCase_getMin() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.getMin(FunctionService::getSelf))
      .hasLinearOrLowerTimeComplexity();
  }

  @Test
  void testCase_getViewOfStoredSelected() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.getViewOfStoredSelected(n -> n % 3 == 0))
      .hasConstantOrLowerTimeComplexity();
  }

  @Test
  void testCase_removeFirst() {
    assertThatOnAnObjectFrom(this::createLinkedList).running(ILinkedList::removeFirst)
      .hasConstantOrLowerTimeComplexity();

  }

  @Test
  void testCase_removeLast() {
    assertThatOnAnObjectFrom(this::createLinkedList).running(ILinkedList::removeLast).hasLinearOrLowerTimeComplexity();
  }

  @Test
  void testCase_toIntArray() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.toIntArray(i -> (i / 2) + 3))
      .hasLinearOrLowerTimeComplexity();
  }

  @Test
  void testCase_toOrdered() {
    assertThatOnAnObjectFrom(this::createLinkedList)
      .running(l -> l.toOrdered(FunctionService::getSelf))
      .hasGivenOrLowerTimeComplexity(
        n -> {
          final var floatingPointN = (double) n;

          return floatingPointN * Math.sqrt(floatingPointN);
        });
  }

  private ILinkedList<Integer> createLinkedList(final int elementCount) {
    final ILinkedList<Integer> list = LinkedList.createEmpty();

    FlowController.forCount(elementCount).run(i -> list.addAtEnd(i - (i % 1000)));

    return list;
  }
}
