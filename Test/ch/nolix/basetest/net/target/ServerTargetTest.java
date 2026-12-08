/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.target;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.target.ServerTarget;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class ServerTargetTest {
  @Test
  void testCase_forHostAndPortAndSecurityModeForConnections() {
    // define test parameters
    final var domain = "nolix.ch";
    final var port = 443;
    final var securityMode = SecurityMode.SSL;

    // execute
    final var result = ServerTarget.forHostAndPortAndSecurityModeForConnections(domain, port, securityMode);

    // verify
    assertThat(result.getHost()).isEqualTo(domain);
    assertThat(result.getPort()).isEqualTo(port);
    assertThat(result.getSecurityMode()).isEqualTo(securityMode);
  }
}
