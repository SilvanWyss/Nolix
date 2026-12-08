/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver;

import static ch.nolix.base.validation.validator.ActionValidator.assertThatRunning;
import static ch.nolix.base.validation.validator.Validator.assertThat;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.clientserver.AbstractApplication;
import ch.nolix.base.net.clientserver.LocalServer;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotSupportMethodException;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class LocalServerTest {
  @Test
  @SuppressWarnings("unchecked")
  void testCase_addApplication() {
    final var applicationMock = mock(AbstractApplication.class);

    try (final var testUnit = new LocalServer()) {
      // execute
      testUnit.addApplication(applicationMock);

      // verify
      assertThat(testUnit.containsDefaultApplication()).isFalse();
      assertThat(testUnit.getStoredApplications()).containsExactly(applicationMock);
    }
  }

  @Test
  @SuppressWarnings("unchecked")
  void testCase_addDefaultApplication() {
    final var applicationMock = mock(AbstractApplication.class);

    try (final var testUnit = new LocalServer()) {
      // execute
      testUnit.addDefaultApplication(applicationMock);

      // verify
      assertThat(testUnit.containsDefaultApplication()).isTrue();
      assertThat(testUnit.getStoredApplications()).containsExactly(applicationMock);
    }
  }

  @Test
  void testCase_asTarget() {
    try (final var testUnit = new LocalServer()) {
      // verify & execution
      assertThatRunning(testUnit::toTarget).throwsException().ofType(ArgumentDoesNotSupportMethodException.class);
    }
  }

  @Test
  void testCase_constructor() {
    try (final var testUnit = new LocalServer()) {
      // verify
      assertThat(testUnit.getSecurityMode()).is(SecurityMode.NONE);
      assertThat(testUnit.isEmpty()).isTrue();
      assertThat(testUnit.containsDefaultApplication()).isFalse();
      assertThat(testUnit.hasClientConnected()).isFalse();
    }
  }
}
