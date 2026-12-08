/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithSchemaCaptor;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithSchemaCaptorTest {
  @Test
  void testCase_getStoredSchema_whenDoesNotHaveSchema() {
    // setup
    final var testUnit = new WithSchemaCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getStoredSchema).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withSchema_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new WithSchemaCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.withSchema(new VoidObject()))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withSchema_whenHasSuccessor() {
    // define test parameters
    final var schema = new VoidObject();

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithSchemaCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withSchema(schema);

    // verify
    assertThat(testUnit.getStoredSchema()).is(schema);
    assertThat(result).is(andNameCaptor);
  }
}
