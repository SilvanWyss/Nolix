/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.arraytool.arrayiteratortest;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ArrayIterator;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;

/**
 * @author Silvan Wyss
 */
final class GetCopyMethodTest {
  @Test
  void testCase_getCopy_whenIsAtEndIndex() {
    // setup step 1: create array
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var element5 = new VoidObject();
    final var element6 = new VoidObject();
    final var array = new Object[] { element1, element2, element3, element4, element5, element6 };

    // setup step 2: Creates testUnit
    final var testUnit = ArrayIterator.forArray(array);
    FlowController.forCount(6).run(testUnit::next);

    // execute
    final var result = testUnit.getCopy();

    // verify part 1: verify testUnit
    assertThat(testUnit.hasNext()).isFalse();

    // verify part 2:verify result
    assertThat(result.hasNext()).isFalse();
  }

  @Test
  void testCase_getCopy_whenIsAtIndexBetweenStartAndEnd() {
    // setup step 1: create array
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var element5 = new VoidObject();
    final var element6 = new VoidObject();
    final var array = new Object[] { element1, element2, element3, element4, element5, element6 };

    // setup step 2: create testUnit
    final var testUnit = ArrayIterator.forArray(array);
    FlowController.forCount(3).run(testUnit::next);

    // execute
    final var result = testUnit.getCopy();

    // verify part 1: verify testUnit
    assertThat(testUnit.next()).is(element4);
    assertThat(testUnit.next()).is(element5);
    assertThat(testUnit.next()).is(element6);
    assertThat(testUnit.hasNext()).isFalse();

    // verify part 2:verify result
    assertThat(result.next()).is(element4);
    assertThat(result.next()).is(element5);
    assertThat(result.next()).is(element6);
    assertThat(result.hasNext()).isFalse();
  }

  @Test
  void testCase_getCopy_whenIsAtStartIndex() {
    // setup step 1: create array
    final var element1 = new VoidObject();
    final var element2 = new VoidObject();
    final var element3 = new VoidObject();
    final var element4 = new VoidObject();
    final var element5 = new VoidObject();
    final var element6 = new VoidObject();
    final var array = new Object[] { element1, element2, element3, element4, element5, element6 };

    // setup step 2: create testUnit
    final var testUnit = ArrayIterator.forArray(array);

    // execute
    final var result = testUnit.getCopy();

    // verify part 1: verify testUnit
    assertThat(testUnit.next()).is(element1);
    assertThat(testUnit.next()).is(element2);
    assertThat(testUnit.next()).is(element3);
    assertThat(testUnit.next()).is(element4);
    assertThat(testUnit.next()).is(element5);
    assertThat(testUnit.next()).is(element6);
    assertThat(testUnit.hasNext()).isFalse();

    // verify part 2: verify result
    assertThat(result.next()).is(element1);
    assertThat(result.next()).is(element2);
    assertThat(result.next()).is(element3);
    assertThat(result.next()).is(element4);
    assertThat(result.next()).is(element5);
    assertThat(result.next()).is(element6);
    assertThat(result.hasNext()).isFalse();
  }
}
