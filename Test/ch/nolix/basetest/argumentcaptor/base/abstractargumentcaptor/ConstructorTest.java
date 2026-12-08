/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.base.abstractargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class ConstructorTest {
  @Test
  void testCase_constructor_whenGivenNextArgumentCaptorIsNotValid() {
    // execute & verify
    assertThatRunning(() -> //
    new AbstractArgumentCaptor<String, VoidObject>(new VoidObject()) {
      // This class is a sub class without additional methods.
    }) //
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }

  @Test
  void testCase_constructor_whenGivenNextArgumentCaptorIsNull() {
    // execute & verify
    assertThatRunning(() -> //
    new AbstractArgumentCaptor<String, VoidObject>(null) {
      // This class is a sub class without additional methods.
    }) //
      .throwsException()
      .ofType(InvalidArgumentException.class);
  }
}
