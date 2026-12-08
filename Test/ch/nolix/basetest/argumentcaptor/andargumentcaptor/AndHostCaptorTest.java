/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.argumentcaptor.andargumentcaptor;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.argumentcaptor.andargumentcaptor.AndHostCaptor;
import ch.nolix.base.argumentcaptor.andargumentcaptor.AndNameCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.net.netcatalog.IpV4Catalog;

/**
 * @author Silvan Wyss
 */
final class AndHostCaptorTest {
  @Test
  void testCase_andHost_whenDoesNotHaveSuccessor() {
    // setup
    final var testUnit = new AndHostCaptor<>();

    // execute & verify
    assertThatRunning(() -> testUnit.andHost("nolix.ch"))
      .throwsException()
      .ofType(ArgumentDoesNotHaveAttributeException.class);
  }

  @Test
  void testCase_andHost_whenHasSuccessor() {
    // define test parameters
    final var host = "nolix.ch";

    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andHost(host);

    // verify
    assertThat(testUnit.getHost()).isEqualTo(host);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_andLocalHost_whenHasSuccessor() {
    // setup
    final var andNameCaptor = new AndNameCaptor<>();
    final var testUnit = new AndHostCaptor<>(andNameCaptor);

    // execute
    final var result = testUnit.andLocalHost();

    // verify
    assertThat(testUnit.getHost()).isEqualTo(IpV4Catalog.LOOP_BACK_ADDRESS);
    assertThat(result).is(andNameCaptor);
  }

  @Test
  void testCase_getHost_whenDoesNotHaveHost() {
    // setup
    final var testUnit = new AndHostCaptor<>();

    // execute & verify
    assertThatRunning(testUnit::getHost).throwsException().ofType(ArgumentDoesNotHaveAttributeException.class);
  }
}
