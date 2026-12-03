/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.clientserver;

import ch.nolix.baseapi.net.target.IApplicationTarget;

/**
 * @author Silvan Wyss
 * @param <C> the type of a {@link BackendClient}
 * @param <S> the type of the application service of the parent application of a
 *            {@link BackendClient}.
 */
public interface BackendClient<C extends BackendClient<C, S>, S> extends Client {
  /**
   * @return the application of the current {@link BackendClient} as target
   */
  IApplicationTarget getApplicationAsTarget();

  /**
   * @return the name of the parent {@link Application} of the current
   *         {@link BackendClient}
   */
  String getApplicationName();

  /**
   * @return the size of the session stack of the current {@link BackendClient}
   */
  int getSessionStackSize();

  /**
   * @return the application service of the parent application of the current
   *         {@link BackendClient}
   */
  S getStoredApplicationService();
}
