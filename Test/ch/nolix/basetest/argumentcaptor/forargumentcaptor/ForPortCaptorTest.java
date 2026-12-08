/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndPortCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForPortCaptorTest {
  @Test
  void testCase_forHttpPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forHttpPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(80);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_forHttpsPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forHttpsPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(443);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_forMsSqlPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forMsSqlPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(1433);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_forPort_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForPortCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forPort(8080))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forPort_whenHasSuccessor() {
    // define test parameters
    final var port = 8080;

    // setup
    final var andPortCaptor = new AndPortCaptor<>();
    final var testUnit = new ForPortCaptor<>(andPortCaptor);

    // execute
    final var result = testUnit.forPort(port);

    // verify
    assertThat(testUnit.getPort()).isEqualTo(port);
    assertThat(result).is(andPortCaptor);
  }

  @Test
  void testCase_getPort_whenDoesNotHavePort() {
    // setup
    final var testUnit = new ForPortCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getPort).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
