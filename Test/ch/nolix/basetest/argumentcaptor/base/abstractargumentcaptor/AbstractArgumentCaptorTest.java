/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.base.abstractargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AbstractArgumentCaptorTest {
  @Test
  void testCase_defaultConstructor() {
    // execute & verify
    assertThatRunning(() -> //
    new AbstractArgumentCaptor<String, VoidObject>() {
      // This class is a sub class without additional methods.
    }) //
      .doesNotThrowException();
  }

  @Test
  void testCase_suArCa_whenDoesNotHaveNextArgumentCaptor() {
    // setup
    final var testUnit = //
    new AbstractArgumentCaptor<String, VoidObject>() {
      // This class is a sub class without additional methods.
    };

    // execute & verify
    assertThatRunning(testUnit::suArCa)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
