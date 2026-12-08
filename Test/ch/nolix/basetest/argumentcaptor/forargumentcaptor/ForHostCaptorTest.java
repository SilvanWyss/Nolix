/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.forargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.forargumentcaptor.ForHostCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ForHostCaptorTest {
  @Test
  void testCase_forHost_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ForHostCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.forHost("nolix.ch"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_forHost_whenHasSuccessor() {
    // define test parameters
    final var domain = "nolix.ch";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forHost(domain);

    // verify
    assertThat(testUnit.getHost()).isEqualTo(domain);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_forLocalAddress_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ForHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.forLocalHost();

    // verify
    assertThat(testUnit.getHost()).isEqualTo("127.0.0.1");
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getHost_whenDoesNotHaveHost() {
    // setup
    final var testUnit = new ForHostCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getHost).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
