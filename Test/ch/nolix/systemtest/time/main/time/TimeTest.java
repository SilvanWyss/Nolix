/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.time.main.time;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.time.main.Time;

/**
 * @author Silvan Wyss
 */
final class TimeTest {
  @Test
  void testCase_withYearAndMonthOfYearAndDayOfMonth() {
    for (var y = 1999; y <= 2099; y++) {
      for (var m = 1; m <= 12; m++) {
        for (var d = 1; d <= 25; d++) {
          // execute
          final var result = Time.withYearAndMonthOfYearAndDayOfMonth(y, m, d);

          // verify
          assertThat(result.getYear()).isEqualTo(y);
          assertThat(result.getMonthOfYearAsInt()).isEqualTo(m);
          assertThat(result.getDayOfMonth()).isEqualTo(d);
        }
      }
    }
  }

  @Test
  void testCase_withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHour() {
    // main loop
    for (var h = 0; h <= 23; h++) {
      for (var m = 0; m <= 59; m++) {
        // execute
        final var result = Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHour(2000, 1, 1, h, m);

        // verify
        assertThat(result.getYear()).isEqualTo(2000);
        assertThat(result.getMonthOfYearAsInt()).isEqualTo(1);
        assertThat(result.getDayOfMonth()).isEqualTo(1);
        assertThat(result.getHourOfDay()).isEqualTo(h);
        assertThat(result.getMinuteOfHour()).isEqualTo(m);
        assertThat(result.getSecondOfMinute()).isEqualTo(0);
        assertThat(result.getMillisecondOfSecond()).isEqualTo(0);
      }
    }
  }
}
