/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.base.abstractargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;

import java.util.function.Supplier;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentHasAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
final class PublicSetBuilderTest {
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
}
