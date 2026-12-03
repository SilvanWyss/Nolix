/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.executoranddataproviderserver;

import ch.nolix.base.net.ssl.NolixConfigurationSslCertificateReader;
import ch.nolix.baseapi.net.executoranddataproviderserver.Slot;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.baseapi.net.ssl.ISslCertificate;

/**
 * @author Silvan Wyss
 */
public final class SslServer extends AbstractServer {
  private final ch.nolix.base.net.senderandreplierserver.SslServer internalWebSocketServer;

  /**
   * Creates a new {@link SslServer} with the given port, htmlPage and
   * sslCertificate.
   * 
   * @param port
   * @param htmlPage
   * @param sslCertificate
   */
  private SslServer(final int port, final String htmlPage, final ISslCertificate sslCertificate) {
    internalWebSocketServer = //
    ch.nolix.base.net.senderandreplierserver.SslServer.forPortAndHtmlPageAndSslCertificate(
      port,
      htmlPage,
      sslCertificate);

    createCloseDependencyTo(internalWebSocketServer);
  }

  /**
   * @param port
   * @param htmlPage
   * @param sslCertificate
   * @return a new {@link SslServer} that listens on the given port and uses the
   *         given htmlPage and sslCertificate
   */
  public static SslServer forPortAndHtmlPageAndSslCertificate(
    final int port,
    final String htmlPage,
    final ISslCertificate sslCertificate) {
    return new SslServer(port, htmlPage, sslCertificate);
  }

  /**
   * @param port
   * @param htmlPage
   * @return a new {@link SslServer} that listens on the given port and uses the
   *         given htmlPage and the default SSL certificate from the local Nolix
   *         configuration
   */
  public static SslServer forPortAndHtmlPageAndSslCertificateFromNolixConfiguration(
    final int port,
    final String htmlPage) {
    final var sslCertificate = //
    NolixConfigurationSslCertificateReader.getDefaultSslCertificateFromLocalNolixConfiguration();

    return new SslServer(port, htmlPage, sslCertificate);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public SecurityMode getSecurityMode() {
    return SecurityMode.SSL;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedDefaultSlot(final Slot defaultSlot) {
    internalWebSocketServer.addDefaultSlot(SenderAndReplierSlot.withNameAndParentServer(defaultSlot.getName(), this));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedSlot(final Slot slot) {
    internalWebSocketServer.addSlot(SenderAndReplierSlot.withNameAndParentServer(slot.getName(), this));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteRemovedSlot(final Slot slot) {
    internalWebSocketServer.removeSlotByName(slot.getName());
  }
}
