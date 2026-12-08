/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.element.property.value;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.FunctionService;
import ch.nolix.system.element.valueproperty.ValueProperty;

/**
 * @author Silvan Wyss
 */
final class ValueTest {
  @Test
  void testCase_forInt() {
    // execute
    final var result = //
    ValueProperty.forIntWithNameAndDefaultValueAndSetter("amount", 0, FunctionService::takeObjectAndDoNothing);

    // verify
    assertThat(result.getName()).isEqualTo("amount");
    assertThat(result.containsAny()).isTrue();
  }
}
