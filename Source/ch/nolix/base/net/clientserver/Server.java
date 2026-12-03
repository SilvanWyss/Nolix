/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.environment.localcomputer.LocalComputer;
import ch.nolix.base.net.target.ServerTarget;
import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.baseapi.net.clientserver.BackendClient;
import ch.nolix.baseapi.net.netattribute.HostHolder;
import ch.nolix.baseapi.net.netattribute.PortHolder;
import ch.nolix.baseapi.net.netcatalog.PortCatalog;
import ch.nolix.baseapi.net.netproperty.SecurityMode;
import ch.nolix.baseapi.net.target.IServerTarget;

/**
 * A {@link Server} listens to {@link BackendClient}s on a specific port.
 * 
 * @author Silvan Wyss
 */
public final class Server extends AbstractServer<Server> implements HostHolder, PortHolder {
  private final ch.nolix.base.net.executoranddataproviderserver.Server internalServer;

  /**
   * Creates a new {@link Server} that will listen to net {@link BackendClient}s
   * on the given port.
   * 
   * @param port
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  private Server(final int port) {
    // Creates the internalServer of the current Server.
    internalServer = ch.nolix.base.net.executoranddataproviderserver.Server.forPortAndHttpMessage(
      port,
      new ServerHttpMessage(getHost(), port).toString());

    // Creates a close dependency between the current Server and its internalServer.
    createCloseDependencyTo(internalServer);
  }

  /**
   * @return a new {@link Server} that will listen to net {@link BackendClient}s
   *         on the HTTP port (80)
   */
  public static Server forHttpPort() {
    return new Server(PortCatalog.HTTP);
  }

  /**
   * @param port
   * @return a new {@link Server} that will listen to net {@link BackendClient}s
   *         on the given port
   * @throws RuntimeException if the given port is not in [0, 65535]
   */
  public static Server forPort(final int port) {
    return new Server(port);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHost() {
    return LocalComputer.getLanIp();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getPort() {
    return internalServer.getPort();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public SecurityMode getSecurityMode() {
    return internalServer.getSecurityMode();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IServerTarget toTarget() {
    return ServerTarget.forHostAndPortAndSecurityModeForConnections(getHost(), getPort(), getSecurityMode());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected Server asConcrete() {
    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedApplication(final Application<?, ?> application) {
    final var name = application.getUrlName();
    final var slot = ServerSlot.withNameAndParentServer(name, this);

    internalServer.addSlot(slot);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteAddedDefaultApplication(final AbstractApplication<?, ?> defaultApplication) {
    final var name = defaultApplication.getUrlName();
    final var defaultSlot = ServerSlot.withNameAndParentServer(name, this);

    internalServer.addDefaultSlot(defaultSlot);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteRemovedApplication(final Application<?, ?> application) {
    final var name = application.getUrlName();

    internalServer.removeSlotByName(name);
  }
}
