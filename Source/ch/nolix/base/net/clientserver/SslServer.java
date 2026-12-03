/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.net.ssl.NolixConfigurationSslCertificateReader;
import ch.nolix.base.net.target.ServerTarget;
import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.baseapi.net.ssl.ISslCertificate;
import ch.nolix.baseapi.net.target.IServerTarget;

/**
 * @author Silvan Wyss
 */
public final class SslServer extends AbstractServer<SslServer> {
  private static final SecurityMode SECURITY_MODE_FOR_CONNECTIONS = SecurityMode.SSL;

  private final ch.nolix.base.net.executoranddataproviderserver.SslServer internalWebSocketServer;

  private final String domain;

  private final int port;

  /**
   * Creates a new {@link SslServer} with the given port, domain and
   * sslCertificate.
   * 
   * @param port
   * @param domain
   * @param sslCertificate
   */
  private SslServer(final int port, final String domain, final ISslCertificate sslCertificate) {
    final var htmlPage = SslServerPage.forDomainAndPort(domain, port);
    final var htmlPageAsString = htmlPage.toString();

    internalWebSocketServer = //
    ch.nolix.base.net.executoranddataproviderserver.SslServer.forPortAndHtmlPageAndSslCertificate(
      port,
      htmlPageAsString,
      sslCertificate);

    this.domain = domain;
    this.port = port;

    createCloseDependencyTo(internalWebSocketServer);
  }

  /**
   * @return a new {@link SslServer} that listens on the HTTPS port and uses the
   *         default domain and the default SSL certificate from the local Nolix
   *         configuration
   */
  public static SslServer forHttpsPortAndDomainAndSslCertificateFromNolixConfiguration() {
    final var domain = NolixConfigurationSslCertificateReader.getDefaultDomainFromLocalNolixConfiguration();

    final var sslCertificate = //
    NolixConfigurationSslCertificateReader.getDefaultSslCertificateFromLocalNolixConfiguration();

    return new SslServer(PortCatalog.HTTPS, domain, sslCertificate);
  }

  /**
   * @param domain
   * @return a new {@link SslServer} that listens on the HTTPS port and uses the
   *         given domain and the default SSL certificate from the local Nolix
   *         configuration
   */
  public static SslServer forHttpsPortAndDomainAndSslCertificateFromNolixConfiguration(
    final String domain) {
    final var sslCertificate = //
    NolixConfigurationSslCertificateReader.getDefaultSslCertificateFromLocalNolixConfiguration();

    return new SslServer(PortCatalog.HTTPS, domain, sslCertificate);
  }

  /**
   * @param port
   * @param domain
   * @return a new {@link SslServer} that listens on the given port and uses the
   *         given domain and the default SSL certificate from the local Nolix
   *         configuration
   */
  public static SslServer forPortAndDomainAndSslCertificateFromNolixConfiguration(
    final int port,
    final String domain) {
    final var sslCertificate = //
    NolixConfigurationSslCertificateReader.getDefaultSslCertificateFromLocalNolixConfiguration();

    return new SslServer(port, domain, sslCertificate);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public SecurityMode getSecurityMode() {
    return internalWebSocketServer.getSecurityMode();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IServerTarget toTarget() {
    return //
    ServerTarget.forHostAndPortAndSecurityModeForConnections(
      domain,
      port,
      SECURITY_MODE_FOR_CONNECTIONS);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected SslServer asConcrete() {
    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedApplication(final Application<?, ?> application) {
    final var executorAndDataProviderSlot = //
    ServerSlot.withNameAndParentServer(application.getUrlName(), this);

    internalWebSocketServer.addSlot(executorAndDataProviderSlot);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedDefaultApplication(final AbstractApplication<?, ?> defaultApplication) {
    final var executorAndDataProviderSlot = //
    ServerSlot.withNameAndParentServer(defaultApplication.getUrlName(), this);

    internalWebSocketServer.addDefaultSlot(executorAndDataProviderSlot);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteRemovedApplication(final Application<?, ?> application) {
    internalWebSocketServer.removeSlotByName(application.getUrlName());
  }
}
