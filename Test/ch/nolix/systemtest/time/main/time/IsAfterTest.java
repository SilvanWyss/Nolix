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
final class IsAfterTest {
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
}
