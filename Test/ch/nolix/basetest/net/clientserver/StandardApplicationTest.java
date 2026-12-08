/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.clientserver;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.base.net.clientserver.StandardApplication;
import ch.nolix.base.net.clientservertestutil.TestSession;
import ch.nolix.system.webapplication.main.WebClient;

/**
 * @author Silvan Wyss
 */
final class StandardApplicationTest {
  @Test
  void testCase_withNameAndApplicationServiceAndInitialSessionClass() {
    // setup
    final var applicationService = new VoidObject();

    // execute
    @SuppressWarnings("unchecked")
    final var result = //
    StandardApplication.withNameAndApplicationServiceAndInitialSessionClass(
      "application",
      applicationService,
      TestSession.withClientClass(WebClient.class).getClass());

    // verify
    assertThat(result.getName()).isEqualTo("application");
    assertThat(result.getStoredApplicationService()).is(applicationService);
    assertThat(result.hasClientConnected()).isFalse();
  }
}
