/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;

/**
 * @author Silvan Wyss
 */
final class ImmutableChainedNodeTest {
  @Test
  void testCase_equals_whenIsBlankAndAnEqualChainedNodeIsGiven() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.equals(ImmutableChainedNode.fromString(""));

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_equals_whenIsBlankAndAnUnequalChainedNodeIsGiven() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.equals(ImmutableChainedNode.fromString("a"));

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_getSingleChildNodeAsInt_whenContainsOneAttributeThatDoesNotRepresentAnInt() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("a(b)");

    // setup verification
    assertThat(testUnit.getChildNodeCount()).isEqualTo(1);

    // execute & verify
    assertThatRunning(testUnit::getSingleChildNodeAsInt)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class);
  }

  @Test
  void testCase_getSingleChildNodeAsInt_whenContainsOneAttributeThatRepresentsAnInt() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("a(10)");

    // setup verification
    assertThat(testUnit.getChildNodeCount()).isEqualTo(1);

    // execute
    final var result = testUnit.getSingleChildNodeAsInt();

    // verify
    assertThat(result).isEqualTo(10);
  }

  @Test
  void testCase_getSingleChildNodeAsInt_whenContainsSeveralAttributes() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("a(10, 20)");

    // setup verification
    assertThat(testUnit.getChildNodeCount()).isEqualTo(2);

    // execute & verify
    assertThatRunning(testUnit::getSingleChildNodeAsInt)
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_getSingleChildNodeAsInt_whenDoesNotContainAttributes() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("a");

    // setup verification
    assertThat(testUnit.containsChildNodes()).isFalse();

    // execute & verify
    assertThatRunning(testUnit::getSingleChildNodeAsInt)
      .throwsException()
      .ofType(EmptyArgumentException.class);
  }

  @Test
  void testCase_isBlank_whenHasHeaderOnly() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("a");

    // execute
    final var result = testUnit.isBlank();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isBlank_whenIsBlank() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.isBlank();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_toInt_whenDoesNotRepresentInt_A1() {
    // setup
    final var testUnit = ImmutableChainedNode.EMPTY_CHAINED_NODE;

    // execute & verify
    assertThatRunning(testUnit::toInt)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode does not represent an Integer.");
  }

  @Test
  void testCase_toInt_whenDoesNotRepresentInt_A2() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("100(x)");

    // execute & verify
    assertThatRunning(testUnit::toInt)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode '100(x)' does not represent an Integer.");
  }

  @Test
  void testCase_toInt_whenRepresentsNegativeInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("-100");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(-100);
  }

  @Test
  void testCase_toInt_whenRepresentsPositiveInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("100");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(100);
  }

  @Test
  void testCase_toInt_whenRepresentsZeroInt() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("0");

    // execute
    final var result = testUnit.toInt();

    // verify
    assertThat(result).isEqualTo(0);
  }

  @Test
  void testCase_toNode_whenHasHeaderOnly() {
    // setup
    final var testUnit = ImmutableChainedNode.withHeader("a");

    // execute
    final var result = testUnit.toNode();

    // verify
    assertThat(result).hasStringRepresentation("a");
  }

  @Test
  void testCase_toNode_whenHasNextNode() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("a.b");

    // execute & verify
    assertThatRunning(testUnit::toNode)
      .throwsException()
      .ofType(UnrepresentingArgumentException.class)
      .withMessage("The given ImmutableChainedNode 'a.b' does not represent a Node.");
  }

  @Test
  void testCase_toNode_whenIsBlank() {
    // setup
    final var testUnit = ImmutableChainedNode.fromString("");

    // execute
    final var result = testUnit.toNode();

    // verify
    assertThat(result).hasStringRepresentation("");
  }
}
