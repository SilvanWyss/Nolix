/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.time.main.time;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.time.main.Time;
import ch.nolix.systemapi.time.main.Weekday;

/**
 * @author Silvan Wyss
 */
final class GetWeekdayTest {
  @Test
  void testCase_getWeekday_whenIs2020_01_01() {
    // setup
    final var testUnit = Time.withYearAndMonthOfYearAndDayOfMonth(2020, 1, 1);

    // execute
    final var result = testUnit.getWeekday();

    // verify
    assertThat(result).isEqualTo(Weekday.WEDNESDAY);
  }

  @Test
  void testCase_getWeekday_whenIs2020_01_02() {
    // setup
    final var testUnit = Time.withYearAndMonthOfYearAndDayOfMonth(2020, 1, 2);

    // execute
    final var result = testUnit.getWeekday();

    // verify
    assertThat(result).isEqualTo(Weekday.THURSDAY);
  }

  @Test
  void testCase_getWeekday_whenIs2020_01_03() {
    // setup
    final var testUnit = Time.withYearAndMonthOfYearAndDayOfMonth(2020, 1, 3);

    // execute
    final var result = testUnit.getWeekday();

    // verify
    assertThat(result).isEqualTo(Weekday.FRIDAY);
  }
}
