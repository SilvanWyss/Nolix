/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.net.ssl;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.net.ssl.SslCertificateKeyReaderHelper;

/**
 * @author Silvan Wyss
 */
final class SslCertificateKeyReaderHelperTest {
  @ParameterizedTest
  @ValueSource(strings = {
  "",
  " ",
  "  ",
  "   ",
  "    ",
  "-----BEGIN PRIVATE KEY-----",
  "-----END PRIVATE KEY-----",
  " -----BEGIN PRIVATE KEY----- ",
  " -----END PRIVATE KEY----- ",
  "  -----BEGIN PRIVATE KEY-----  ",
  "  -----END PRIVATE KEY-----  " })
  void testCase_isKeyLine_whenGivenLineIsNotAKeyLine(final String line) {
    // execute
    final var result = SslCertificateKeyReaderHelper.isKeyLine(line);

    // verify
    assertThat(result).isFalse();
  }
}
