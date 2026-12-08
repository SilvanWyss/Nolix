/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor.withnodedatabasecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithNodeDatabaseCaptor;
import ch.nolix.baseapi.document.node.IMutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithTemporaryInMemoryNodeDatabaseTest {
  @Test
  void testCase_withTemporaryInMemoryNodeDatabase_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithNodeDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::withTemporaryInMemoryNodeDatabase)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withTemporaryInMemoryNodeDatabase_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithNodeDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withTemporaryInMemoryNodeDatabase();

    // verify
    assertThat(testUnit.getStoredNodeDatabase()).isOfType(IMutableNode.class);
    assertThat(result).is(andNameCaptor);
  }
}
