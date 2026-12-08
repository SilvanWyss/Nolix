/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.base;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.function.Supplier;

//JUnit import
import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentHasAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * @author Silvan Wyss
 */
final class AbstractArgumentCaptorTest {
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
  void testCase_publicSetBuilder_whenGivenBuilderIsNull() {
    // setup
    final var testUnit = new AbstractArgumentCaptor<String, VoidObject>() {
      public void publicSetBuilder(final Supplier<VoidObject> builder) {
        setBuilder(builder);
      }
    };

    // execute & verify
    assertThatRunning(() -> testUnit.publicSetBuilder(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given builder is null.");
  }

  @Test
  void testCase_publicSetBuilder_whenHasAlreadyBuilder() {
    // setup
    final var testUnit = new AbstractArgumentCaptor<String, VoidObject>() {
      public void publicSetBuilder(final Supplier<VoidObject> builder) {
        setBuilder(builder);
      }
    };
    testUnit.publicSetBuilder(VoidObject::new);

    // execute & verify
    assertThatRunning(() -> testUnit.publicSetBuilder(VoidObject::new))
      .throwsException()
      .ofType(ArgumentHasAttributeException.class);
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
