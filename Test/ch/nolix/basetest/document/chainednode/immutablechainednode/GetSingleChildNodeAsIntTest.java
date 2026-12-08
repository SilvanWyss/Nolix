/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednode;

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
final class GetSingleChildNodeAsIntTest {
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
}
