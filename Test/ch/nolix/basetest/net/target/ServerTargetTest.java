/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.target;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.target.ServerTarget;
import ch.nolix.base.testing.standardtest.StandardTest;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class ServerTargetTest extends StandardTest {
  @Test
  void testCase_forHostAndPortAndSecurityModeForConnections() {
    // define test parameters
    final var domain = "nolix.ch";
    final var port = 443;
    final var securityMode = SecurityMode.SSL;

    // execute
    final var result = ServerTarget.forHostAndPortAndSecurityModeForConnections(domain, port, securityMode);

    // verify
    expect(result.getHost()).isEqualTo(domain);
    expect(result.getPort()).isEqualTo(port);
    expect(result.getSecurityMode()).isEqualTo(securityMode);
  }
}
