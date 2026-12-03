/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.ssl;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.foundation.nolixenvironment.NolixEnvironmentService;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.net.ssl.ISslCertificate;

/**
 * @author Silvan Wyss
 */
public final class NolixConfigurationSslCertificateReader {
  /**
   * Prevents that an instance of the
   * {@link NolixConfigurationSslCertificateReader} can be created.
   */
  private NolixConfigurationSslCertificateReader() {
  }

  /**
   * @return the default {@link ISslCertificate} from the local Nolix
   *         configuration
   */
  public static ISslCertificate getDefaultSslCertificateFromLocalNolixConfiguration() {
    final var localNolixConfiguration = getNolixConfiguration();

    return getDefaultSslCertificateFromNolixConfiguration(localNolixConfiguration);
  }

  /**
   * @return the default domain from the local Nolix configuration
   */
  public static String getDefaultDomainFromLocalNolixConfiguration() {
    final var localNolixConfiguration = getNolixConfiguration();

    return getDefaultDomainFromNolixConfiguration(localNolixConfiguration);
  }

  /**
   * @param defaultSslCertificateConfiguration
   * @return the default domain of the given defaultSslCertificateConfiguration
   */
  private static String getDefaultDomainFromDefaultCertificateConfiguration(
    final Node<?> defaultSslCertificateConfiguration) {
    return //
    defaultSslCertificateConfiguration
      .getStoredFirstChildNodeWithHeader(NolixConfigurationSslCertificateReaderHeaderCatalog.DOMAIN_HEADER)
      .getSingleChildNodeHeader();
  }

  /**
   * @param nolixConfiguration
   * @return the default domain of the given nolixConfiguration
   */
  private static String getDefaultDomainFromNolixConfiguration(final Node<?> nolixConfiguration) {
    final var defaultSslCertificateConfiguration = nolixConfiguration
      .getStoredFirstChildNodeWithHeader(
        NolixConfigurationSslCertificateReaderHeaderCatalog.DEFAULT_SSL_CERTIFICATE_HEADER);

    return getDefaultDomainFromDefaultCertificateConfiguration(defaultSslCertificateConfiguration);
  }

  /**
   * @param defaultSslCertificateConfiguration
   * @return the default SSL certificate of the given
   *         defaultSslCertificateConfiguration
   */
  private static ISslCertificate getDefaultSslCertificateFromDefaultCertificateConfiguration(
    final Node<?> defaultSslCertificateConfiguration) {
    final var publicKeyPemFilePath = defaultSslCertificateConfiguration
      .getStoredFirstChildNodeWithHeader(NolixConfigurationSslCertificateReaderHeaderCatalog.PUBLIC_KEY_PEM_FILE_HEADER)
      .getSingleChildNodeHeader();

    final var privateKeyPemFilePath = defaultSslCertificateConfiguration
      .getStoredFirstChildNodeWithHeader(
        NolixConfigurationSslCertificateReaderHeaderCatalog.PRIVATE_KEY_PEM_FILE_HEADER)
      .getSingleChildNodeHeader();

    return new SslCertificate(publicKeyPemFilePath, privateKeyPemFilePath);
  }

  /**
   * @param nolixConfiguration
   * @return the default SSL certificate of the given nolixConfiguration
   */
  private static ISslCertificate getDefaultSslCertificateFromNolixConfiguration(final Node<?> nolixConfiguration) {
    final var defaultSslCertificateConfiguration = nolixConfiguration
      .getStoredFirstChildNodeWithHeader(
        NolixConfigurationSslCertificateReaderHeaderCatalog.DEFAULT_SSL_CERTIFICATE_HEADER);

    return getDefaultSslCertificateFromDefaultCertificateConfiguration(defaultSslCertificateConfiguration);
  }

  /**
   * @return the Nolix configuration of the local machine
   */
  private static Node<?> getNolixConfiguration() {
    return ImmutableNode.fromFile(NolixEnvironmentService.getNolixConfigurationFilePath());
  }
}
