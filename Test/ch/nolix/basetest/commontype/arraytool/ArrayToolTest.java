/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.commontype.arraytool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.commontype.arraytool.ArrayTool;

/**
 * @author Silvan Wyss
 */
final class ArrayToolTest {
  @Test
  void testCase_onArray_fromIndex_write() {
    // setup
    final var array = new byte[10];
    final var testUnit = new ArrayTool();

    // execute
    final var result = testUnit.onArray(array).fromIndex(2).write(new byte[] { 30, 40, 50 });

    // verify part 1
    assertThat(array[0]).isEqualTo(0);
    assertThat(array[1]).isEqualTo(0);
    assertThat(array[2]).isEqualTo(30);
    assertThat(array[3]).isEqualTo(40);
    assertThat(array[4]).isEqualTo(50);
    assertThat(array[5]).isEqualTo(0);
    assertThat(array[6]).isEqualTo(0);
    assertThat(array[7]).isEqualTo(0);
    assertThat(array[8]).isEqualTo(0);
    assertThat(array[9]).isEqualTo(0);

    // verify part 2
    assertThat(result.andGetNextIndex()).isEqualTo(5);
  }
}
