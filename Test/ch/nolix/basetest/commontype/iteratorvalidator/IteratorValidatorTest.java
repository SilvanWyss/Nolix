/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.iteratorvalidator;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.Iterator;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.iteratorvalidator.IteratorValidator;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotSupportMethodException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class IteratorValidatorTest {
  @Test
  void testCase_assertHasNext_whenGivenIteratorDoesNotHaveNext() {
    // setup
    final var iterator = //
    new Iterator<VoidObject>() {
      @Override
      public boolean hasNext() {
        return false;
      }

      @Override
      public VoidObject next() {
        throw ArgumentDoesNotSupportMethodException.forArgumentAndMethodName(this, "next");
      }
    };
    final var testUnit = new IteratorValidator();

    // execute & verify
    assertThatRunning(() -> testUnit.assertHasNext(iterator))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_assertHasNext_whenGivenIteratorHasNext() {
    // setup
    final var iterator = //
    new Iterator<VoidObject>() {
      @Override
      public boolean hasNext() {
        return true;
      }

      @Override
      public VoidObject next() {
        return new VoidObject();
      }
    };
    final var testUnit = new IteratorValidator();

    // execute & verify
    assertThatRunning(() -> testUnit.assertHasNext(iterator)).doesNotThrowException();
  }

  @Test
  void testCase_assertHasNext_whenGivenIteratorIsNull() {
    // setup
    final var testUnit = new IteratorValidator();

    // execute & verify
    assertThatRunning(() -> testUnit.assertHasNext(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given Iterator is null.");
  }
}
