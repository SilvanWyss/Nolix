/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.node;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.document.node.AbstractNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsOutOfRangeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;

/**
 * @author Silvan Wyss
 * @param <N> the type of the tested {@link AbstractNode}s of a
 *            {@link BaseNodeTest}
 */
abstract class BaseNodeTest<N extends AbstractNode<N>> {
  protected abstract N createBlankNode();

  protected abstract N createNodeWithHeader(String header);

  protected abstract N createNodeWithHeaderAndChildNodes(String header, String... childNodes);

  @ParameterizedTest
  @ValueSource(strings = {
  "LoremXIpsum",
  "Lorem$Ipsum",
  "Lorem(Ipsum",
  "Lorem)Ipsum",
  "Lorem[Ipsum",
  "Lorem]Ipsum",
  "Lorem.Ipsum",
  "Lorem,Ipsum",
  "Lorem Ipsum" })
  void testCase_getHeader(final String header) {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes(header);

    // execute
    final var result = testUnit.getHeader();

    // verify
    assertThat(result).isEqualTo(header);
  }

  @Test
  void testCase_getStoredChildNodeAtOneBasedIndex() {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes("a", "b", "c", "d");

    // execute
    final N result1 = testUnit.getStoredChildNodeAtOneBasedIndex(1);
    final N result2 = testUnit.getStoredChildNodeAtOneBasedIndex(2);
    final N result3 = testUnit.getStoredChildNodeAtOneBasedIndex(3);

    // verify part 1
    assertThat(result1.toString()).isEqualTo("b");
    assertThat(result2.toString()).isEqualTo("c");
    assertThat(result3.toString()).isEqualTo("d");

    // verify part 2
    assertThatRunning(
      () -> testUnit.getStoredChildNodeAtOneBasedIndex(-1)).throwsException()
      .ofType(ArgumentIsOutOfRangeException.class);
    assertThatRunning(
      () -> testUnit.getStoredChildNodeAtOneBasedIndex(0)).throwsException()
      .ofType(ArgumentIsOutOfRangeException.class);
    assertThatRunning(
      () -> testUnit.getStoredChildNodeAtOneBasedIndex(4)).throwsException()
      .ofType(ArgumentIsOutOfRangeException.class);
  }

  @Test
  void testCase_getStoredSingleChildNode_1A() {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes("a", "b");

    // execute
    final N result = testUnit.getStoredSingleChildNode();

    // verify
    assertThat(result.toString()).isEqualTo("b");
  }

  @Test
  void testCase_getStoredSingleChildNode_1B() {
    // setup
    final N testUnit = createBlankNode();

    // execute
    assertThatRunning(testUnit::getStoredSingleChildNode).throwsException().ofType(EmptyArgumentException.class);
  }

  @Test
  final void testCase_getStoredSingleChildNode_whenNodeContains1ChildNode() {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes("a", "b");

    // execute
    final N result = testUnit.getStoredSingleChildNode();

    // verify
    assertThat(result).hasStringRepresentation("b");
  }

  @Test
  final void testCase_getStoredSingleChildNode_whenNodeDoesNotContainChildNodes() {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes("a");

    // execute & verify
    assertThatRunning(testUnit::getStoredSingleChildNode).throwsException().ofType(EmptyArgumentException.class);
  }

  @Test
  void testCase_toString_1() {
    // setup
    final N testUnit = createNodeWithHeaderAndChildNodes("a", "b", "c", "d");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("a(b,c,d)");
  }

  @ParameterizedTest
  @CsvSource({
  "'Lorem(', 'Lorem$O'",
  "'Lorem)', 'Lorem$C'",
  "'Lorem,', 'Lorem$M'"
  })
  void testCase_toString_2(final String header, final String expectedResult) {
    // setup
    final N testUnit = createNodeWithHeader(header);

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo(expectedResult);
  }
}
