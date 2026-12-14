/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.optionalvalue;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.objectdata.model.OptionalValueField;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;

/**
 * @author Silvan Wyss
 */
final class OptionalValueTest {
  @Test
  void testCase_clear() {
    // setup
    final var testUnit = OptionalValueField.withInitialValue("LoremIpsum");

    // execute
    testUnit.clear();

    // verify
    assertThat(testUnit.isEmpty()).isTrue();
  }

  @Test
  void testCase_constructor() {
    // execute
    final var result = OptionalValueField.withValueType(String.class);

    // verify
    assertThat(result.getState()).isEqualTo(DatabaseObjectState.NEW);
    assertThat(result.isOpen()).isTrue();
    assertThat(result.isDeleted()).isFalse();
    assertThat(result.isConnectedWithRealDatabase()).isFalse();
    assertThat(result.isOptional()).isTrue();
    assertThat(result.isEmpty()).isTrue();
  }

  @Test
  void testCase_setValue() {
    // setup
    final var testUnit = OptionalValueField.withValueType(String.class);

    // execute
    testUnit.setValue("LoremIpsum");

    // verify
    assertThat(testUnit.containsAny()).isTrue();
    assertThat(testUnit.getStoredValue()).isEqualTo("LoremIpsum");
  }
}
