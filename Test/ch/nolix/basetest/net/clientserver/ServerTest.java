/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.environment.localcomputer.LocalComputer;
import ch.nolix.base.net.clientserver.Server;
import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class ServerTest {
  @Test
  void testCase_forHttpPort() {
    try (final var testUnit = Server.forHttpPort()) {
      // verify
      assertThat(testUnit.getHost()).isEqualTo(LocalComputer.getLanIp());
      assertThat(testUnit.getPort()).isEqualTo(PortCatalog.HTTP);
      assertThat(testUnit.getSecurityMode()).is(SecurityMode.NONE);
      assertThat(testUnit.getStoredApplications()).isEmpty();
      assertThat(testUnit.containsDefaultApplication()).isFalse();
    }
  }
}
