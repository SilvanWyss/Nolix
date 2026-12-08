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
final class ToUrlTest {
  @Test
  void testCase_toUrl_forCustomPortAndNoneSecurityMode() {
    // setup
    final var testUnit = ApplicationTarget
      .forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections(
        "nolix.tech",
        50000,
        "Demo Application",
        "demo_application",
        SecurityMode.NONE);

    // execute
    final var result = testUnit.toUrl();

    // verify
    assertThat(result).isEqualTo("http://nolix.tech:50000?app=demo_application");
  }

  @Test
  void testCase_toUrl_forCustomPortAndSslSecurityMode() {
    // setup
    final var testUnit = ApplicationTarget
      .forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections(
        "nolix.tech",
        50000,
        "Demo Application",
        "demo_application",
        SecurityMode.SSL);

    // execute
    final var result = testUnit.toUrl();

    // verify
    assertThat(result).isEqualTo("https://nolix.tech:50000?app=demo_application");
  }

  @Test
  void testCase_toUrl_forHttpPortAndNoneSecurityMode() {
    // setup
    final var testUnit = ApplicationTarget
      .forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections(
        "nolix.tech",
        PortCatalog.HTTP,
        "Demo Application",
        "demo_application",
        SecurityMode.NONE);

    // execute
    final var result = testUnit.toUrl();

    // verify
    assertThat(result).isEqualTo("http://nolix.tech?app=demo_application");
  }

  @Test
  void testCase_toUrl_forHttpsPortAndSslSecurityMode() {
    // setup
    final var testUnit = ApplicationTarget
      .forHostAndPortAndApplicationInstanceNameAndApplicationUrlInstanceNameAndSecurityModeForConnections(
        "nolix.tech",
        PortCatalog.HTTPS,
        "Demo Application",
        "demo_application",
        SecurityMode.SSL);

    // execute
    final var result = testUnit.toUrl();

    // verify
    assertThat(result).isEqualTo("https://nolix.tech?app=demo_application");
  }
}
