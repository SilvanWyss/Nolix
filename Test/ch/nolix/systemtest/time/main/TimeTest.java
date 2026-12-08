/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.time.main;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.system.time.main.Time;
import ch.nolix.systemapi.time.main.Weekday;

/**
 * @author Silvan Wyss
 */
final class TimeTest {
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

  @Test
  void testCase_isAfter_whenGivenTimeEquals() {
    // setup
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isAfter(time);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isAfter_whenGivenTimeIsAfter() {
    // setup
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      03,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isAfter(time);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isAfter_whenGivenTimeIsBefore() {
    // setup
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      01,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isAfter(time);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isBefore_whenGivenTimeEquals() {
    // setup
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isBefore(time);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isBefore_whenGivenTimeIsAfter() {
    // setup
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      02,
      00,
      00,
      00,
      000);
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      03,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isBefore(time);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_isBefore_whenGivenTimeIsBefore() {
    // setup
    final var time = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      01,
      00,
      00,
      00,
      000);
    final var testUnit = //
    Time.withYearAndMonthOfYearAndDayOfMonthAndHourOfDayAndMinOfHourAndSecOfMinAndMillisecOfSec(
      2030,
      06,
      01,
      00,
      00,
      00,
      000);

    // execute
    final var result = testUnit.isBefore(time);

    // verify
    assertThat(result).isFalse();
  }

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
