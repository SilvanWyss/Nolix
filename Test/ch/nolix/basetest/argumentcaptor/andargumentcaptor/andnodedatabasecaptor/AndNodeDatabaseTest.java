/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor.andnodedatabasecaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNodeDatabaseCaptor;
import ch.nolix.base.document.node.MutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndNodeDatabaseTest {
  @Test
  void testCase_andNodeDatabase_whenDoesNotHaveSuccessor() {
    // define test parameters
    final var nodeDatabase = MutableNode.createEmpty();

    // setup
    final var testUnit = new AndNodeDatabaseCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andNodeDatabase(nodeDatabase))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andNodeDatabase_whenHasSuccessor() {
    // define test parameters
    final var nodeDatabase = MutableNode.createEmpty();

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndNodeDatabaseCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andNodeDatabase(nodeDatabase);

    // verify
    assertThat(testUnit.getStoredNodeDatabase()).is(nodeDatabase);
    assertThat(result).is(andNameCaptor);
  }
}
