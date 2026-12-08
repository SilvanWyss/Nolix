/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.toargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.toargumentcaptor.ToHostCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class ToHostCaptorTest {
  @Test
  void testCase_getHost_whenDoesNotHaveHost() {
    // setup
    final var testUnit = new ToHostCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getHost).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_toHost_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new ToHostCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.toHost("nolix.ch"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_toHost_whenHasSuccessor() {
    // define test parameters
    final var domain = "nolix.ch";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ToHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.toHost(domain);

    // verify
    assertThat(testUnit.getHost()).isEqualTo(domain);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_toLocalHost_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new ToHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.toLocalHost();

    // verify
    assertThat(testUnit.getHost()).isEqualTo("127.0.0.1");
    assertThat(result).is(andNameCaptor);
  }
}
