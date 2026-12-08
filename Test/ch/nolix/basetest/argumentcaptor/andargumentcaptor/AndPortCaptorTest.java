/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class AndPortCaptorTest {
  @Test
  void testCase_andHttpPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andHttpPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(80);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_andHttpsPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andHttpsPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(443);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_andMsSqlPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andMsSqlPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(1433);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_andPort_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndPortCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andPort(8000))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andPort_whenHasSuccessor() {
    // define test parameters
    final var port = 8000;

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andPort(port);

    // verify
    assertThat(testUnit.getPort()).isEqualTo(port);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getPort_whenDoesNotHavePort() {
    // setup
    final var testUnit = new AndPortCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getPort).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
