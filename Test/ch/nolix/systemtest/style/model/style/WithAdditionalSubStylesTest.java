/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.style.model.style;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.style.model.SelectingStyle;
import ch.nolix.system.style.model.Style;

/**
 * @author Silvan Wyss
 */
final class WithAdditionalSubStylesTest {
  @Test
  void testCase_withAdditionalSubStyles_whenContainsAny() {
    // setup
    final var subStyle1 = SelectingStyle.EMPTY;
    final var subStyle2 = SelectingStyle.EMPTY;
    final var subStyle3 = SelectingStyle.EMPTY;
    final var subStyle4 = SelectingStyle.EMPTY;
    final var testUnit = Style.EMPTY.withAdditionalSubStyles(subStyle1, subStyle2);

    // execute
    final var result = testUnit.withAdditionalSubStyles(subStyle3, subStyle4);

    // verify
    assertThat(result.getAttachingAttributes()).isEmpty();
    final var subStyles = result.getSubStyles();
    assertThat(subStyles).hasElementCount(4);
    assertThat(subStyles.getStoredAtOneBasedIndex(1)).is(subStyle1);
    assertThat(subStyles.getStoredAtOneBasedIndex(2)).is(subStyle2);
    assertThat(subStyles.getStoredAtOneBasedIndex(3)).is(subStyle3);
    assertThat(subStyles.getStoredAtOneBasedIndex(4)).is(subStyle4);
  }

  @Test
  void testCase_withAdditionalSubStyles_whenIsEmpty() {
    // setup
    final var subStyle1 = SelectingStyle.EMPTY;
    final var subStyle2 = SelectingStyle.EMPTY;
    final var testUnit = Style.EMPTY;

    // execute
    final var result = testUnit.withAdditionalSubStyles(subStyle1, subStyle2);

    // verify
    assertThat(result.getAttachingAttributes()).isEmpty();
    final var subStyles = result.getSubStyles();
    assertThat(subStyles).hasElementCount(2);
    assertThat(subStyles.getStoredAtOneBasedIndex(1)).is(subStyle1);
    assertThat(subStyles.getStoredAtOneBasedIndex(2)).is(subStyle2);
  }
}
