/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.target.applicationinstancetarget;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.net.target.ApplicationTarget;
import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.net.netproperty.SecurityMode;

/**
 * @author Silvan Wyss
 */
final class ApplicationInstanceTargetTest {
  @Test
  void testCase_forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections() {
    // execute
    final var result = ApplicationTarget
      .forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections(
        "nolix.tech",
        PortCatalog.HTTPS,
        "Demo Application",
        "demo_application",
        SecurityMode.SSL);

    // verify
    assertThat(result.getHost()).isEqualTo("nolix.tech");
    assertThat(result.getPort()).isEqualTo(PortCatalog.HTTPS);
    assertThat(result.getApplicationName()).isEqualTo("Demo Application");
    assertThat(result.getUrlApplicationName()).isEqualTo("demo_application");
    assertThat(result.getSecurityMode()).isEqualTo(SecurityMode.SSL);
  }
}
