/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.commontype.arraytool;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ArrayIterator;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;

/**
 * @author Silvan Wyss
 */
final class ArrayIteratorTest {
  @Test
  void testCase_next_whenDoesNotHaveMoreElements() {
    // setup
    final var array = new Object[10];
    final var testUnit = ArrayIterator.forArray(array);
    FlowController.forCount(10).run(testUnit::next);

    // verify setup
    assertThat(testUnit.hasNext()).isFalse();

    // execute & verify
    assertThatRunning(testUnit::next).throwsException().ofType(NoSuchElementException.class);
  }
}
