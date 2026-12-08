/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.modelflyweight.entityflyweight;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.system.objectdata.modelflyweight.EntityFlyWeight;

/**
 * @author Silvan Wyss
 */
final class WithInsertActionTest {
  @Test
  void testCase_withInsertAction() {
    // setup
    final var insertAction = Mockito.mock(Runnable.class);

    // execute
    final var testUnit = EntityFlyWeight.withInsertAction(insertAction);

    // verify
    assertThat(testUnit.isEffectual()).isTrue();
  }

  @Test
  void testCase_withInsertAction_whenGivenInsertActionIsNull() {
    // execute & verify
    assertThatRunning(() -> EntityFlyWeight.withInsertAction(null))
      .throwsException()
      .ofType(ArgumentIsNullException.class)
      .withMessage("The given insert action is null.");
  }
}
