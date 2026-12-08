/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.webgui.base;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.system.webgui.base.AbsoluteOrRelativeInt;

/**
 * @author Silvan Wyss
 */
final class AbsoluteOrRelativeIntTest {
  @Test
  void testCase_fromSpecification_whenGivenSpecificationSpecifiesAPercentage() {
    // setup
    final var specification = ImmutableNode.fromString("Width(20%)");

    // execute
    final var result = AbsoluteOrRelativeInt.fromSpecification(specification);

    // verify
    assertThat(result.isRelative()).isTrue();
    assertThat(result.getPercentage()).isEqualTo(0.2);
  }

  @Test
  void testCase_fromSpecification_whenGivenSpecificationSpecifiesAValue() {
    // setup
    final var specification = ImmutableNode.fromString("Width(500)");

    // execute
    final var result = AbsoluteOrRelativeInt.fromSpecification(specification);

    // verify
    assertThat(result.isAbsolute()).isTrue();
    assertThat(result.getAbsoluteValue()).isEqualTo(500);
  }

  @Test
  void testCase_getAbsoluteValue_whenIsRelative() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute & verify
    assertThatRunning(testUnit::getAbsoluteValue)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class)
      .withMessage("The given AbsoluteOrRelativeInt 'AbsoluteOrRelativeInt(20%)' does not have a absolute value.");
  }

  @Test
  void testCase_getPercentage_whenIsAbsolute() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute & verify
    assertThatRunning(testUnit::getPercentage)
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class)
      .withMessage("The given AbsoluteOrRelativeInt 'AbsoluteOrRelativeInt(500)' does not have a percentage.");
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsAbsolute() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(200);

    // verify
    assertThat(result).isEqualTo(500);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsAbsoluteAndTheGivenHundredPercentValueIsZero() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withIntValue(500);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(0);

    // verify
    assertThat(result).isEqualTo(500);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsRelative() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(200);

    // verify
    assertThat(result).isEqualTo(40);
  }

  @Test
  void testCase_getValueRelativeToHundredPercentValue_whenIsRelativeAndTheGivenHundredPercentValueIsZero() {
    // setup
    final var testUnit = AbsoluteOrRelativeInt.withPercentage(0.2);

    // execute
    final var result = testUnit.getValueRelativeToHundredPercentValue(0);

    // verify
    assertThat(result).isEqualTo(0);
  }

  @Test
  void testCase_withIntValue() {
    // execute
    final var result = AbsoluteOrRelativeInt.withIntValue(500);

    // verify
    assertThat(result.isAbsolute()).isTrue();
    assertThat(result.getAbsoluteValue()).isEqualTo(500);
  }

  @Test
  void testCase_withPercentage() {
    // execute
    final var result = AbsoluteOrRelativeInt.withPercentage(0.2);

    // verify
    assertThat(result.isRelative()).isTrue();
    assertThat(result.getPercentage()).isEqualTo(0.2);
  }

  @Test
  void testCase_withPercentage_whenGivenPercentageIsNegative() {
    // execute & verify
    assertThatRunning(() -> AbsoluteOrRelativeInt.withPercentage(-0.2))
      .throwsException()
      .ofType(NegativeArgumentException.class)
      .withMessage("The given percentage '-0.2' is negative.");
  }
}
