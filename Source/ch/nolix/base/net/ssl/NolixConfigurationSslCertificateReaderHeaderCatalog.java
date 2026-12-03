/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.ssl;

/**
 * @author Silvan Wyss
 */
public final class NolixConfigurationSslCertificateReaderHeaderCatalog {
  public static final String DEFAULT_SSL_CERTIFICATE_HEADER = "DefaultSSLCertificate";

  public static final String DOMAIN_HEADER = "Domain";

  public static final String PUBLIC_KEY_PEM_FILE_HEADER = "PublicKeyPEMFile";

  public static final String PRIVATE_KEY_PEM_FILE_HEADER = "PrivateKeyPEMFile";

  /**
   * Prevents that an instance of the
   * {@link NolixConfigurationSslCertificateReaderHeaderCatalog} can be created.
   */
  private NolixConfigurationSslCertificateReaderHeaderCatalog() {
  }
}
