/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.math.bigdecimalmath;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import ch.nolix.system.math.bigdecimalmath.ComplexNumber;
import ch.nolix.system.math.bigdecimalmath.ComplexSequenceDefinedBy1Predecessor;

/**
 * @author Silvan Wyss
 */
final class ComplexSequenceDefinedBy1PredecessorTest {
  @Test
  void testCase_getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne_1() {
    // setup
    final var testUnit = //
    ComplexSequenceDefinedBy1Predecessor.withFirstValueAndNextValueFunction(
      ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(0.0, 0.0, 20),
      p -> p.getPower2().getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)));

    // execute & verify
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(2.5), 4))
      .isEqualTo(3);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(12.5), 4))
      .isEqualTo(4);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(112.5), 4))
      .isEqualTo(-1);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(1112.5), 4))
      .isEqualTo(-1);
  }

  @Test
  void testCase_getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne_2() {
    // setup
    final var testUnit = //
    ComplexSequenceDefinedBy1Predecessor.withFirstValueAndNextValueFunction(
      ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(0.0, 0.0, 20),
      p -> p.getPower2().getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)));

    // execute & verify
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(2.5), 1))
      .isEqualTo(-1);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(2.5), 2))
      .isEqualTo(-1);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(2.5), 3))
      .isEqualTo(3);
    assertThat(testUnit.getIterationCountWhereSquaredMagnitudeOfValueExceedsLimitOrMinusOne(BigDecimal.valueOf(2.5), 4))
      .isEqualTo(3);
  }

  @Test
  void testCase_getSquaredMagnitudeOfValueAtOneBasedIndex() {
    // setup
    final var testUnit = //
    ComplexSequenceDefinedBy1Predecessor.withFirstValueAndNextValueFunction(
      ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(0.0, 0.0, 20),
      p -> p.getPower2().getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)));

    // execute & verify
    assertThat(testUnit.getSquaredMagnitudeOfValueAtOneBasedIndex(1)).isEqualTo(BigDecimal.valueOf(0.0).setScale(20));
    assertThat(testUnit.getSquaredMagnitudeOfValueAtOneBasedIndex(2)).isEqualTo(BigDecimal.valueOf(1.0).setScale(20));
    assertThat(testUnit.getSquaredMagnitudeOfValueAtOneBasedIndex(3)).isEqualTo(BigDecimal.valueOf(4.0).setScale(20));
    assertThat(testUnit.getSquaredMagnitudeOfValueAtOneBasedIndex(4)).isEqualTo(BigDecimal.valueOf(25.0).setScale(20));
  }

  @Test
  void testCase_getValueAtOneBasedIndex() {
    // setup
    final var testUnit = //
    ComplexSequenceDefinedBy1Predecessor.withFirstValueAndNextValueFunction(
      ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(0.0, 0.0, 20),
      p -> p.getPower2().getSum(ComplexNumber.withRealComponentAndImaginaryComponent(1.0, 0.0)));

    // execute & verify
    assertThat(testUnit.getValueAtOneBasedIndex(1))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(0.0, 0.0, 20));
    assertThat(testUnit.getValueAtOneBasedIndex(2))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(1.0, 0.0, 20));
    assertThat(testUnit.getValueAtOneBasedIndex(3))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(2.0, 0.0, 20));
    assertThat(testUnit.getValueAtOneBasedIndex(4))
      .isEqualTo(ComplexNumber.withRealComponentAndImaginaryComponentAndDecimalPlaceCount(5.0, 0.0, 20));
  }
}
