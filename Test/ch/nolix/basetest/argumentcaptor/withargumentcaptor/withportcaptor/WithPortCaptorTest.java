/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.withargumentcaptor.withportcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.base.argumentcaptor.withargumentcaptor.WithPortCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 */
final class WithPortCaptorTest {
  @Test
  void testCase_getPort_whenDoesNotHavePort() {
    // setup
    final var testUnit = new WithPortCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getPort).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_withHttpPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withHttpPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(80);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_withHttpsPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withHttpsPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(443);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_withMsSqlPort_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new WithPortCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.withMsSqlPort();

    // verify
    assertThat(testUnit.getPort()).isEqualTo(1433);
    assertThat(result).is(andNameCaptor);
  }
}
