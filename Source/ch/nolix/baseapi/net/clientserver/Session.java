/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.clientserver;

import ch.nolix.baseapi.generalstate.staterequest.AlivenessRequestable;
import ch.nolix.baseapi.objectcomposition.applicationcomponent.ClientComponent;
import ch.nolix.baseapi.programcontrol.refresh.Refreshable;

/**
 * @author Silvan Wyss
 * @param <C> the type of the parent {@link BackendClient} of a {@link Session}
 * @param <S> the type of the application service of the parent
 *            {@link Application} of the parent {@link BackendClient} of a
 *            {@link Session}
 */
public interface Session<C extends BackendClient<C, S>, S>
extends AlivenessRequestable, ClientComponent<C>, Refreshable {
  /**
   * @return the name of the parent {@link Application} of the parent
   *         {@link BackendClient} of the current {@link Session}
   */
  String getApplicationName();

  /**
   * @return the client class of the current {@link Session}
   */
  Class<?> getClientClass();

  /**
   * @return the application service of the parent {@link Application} of the
   *         parent {@link BackendClient} of the current {@link Session}
   */
  S getStoredApplicationService();

  /**
   * @return true if the current {@link Session} has a frame {@link Session},
   *         false otherwise
   */
  boolean hasFrameSession();

  /**
   * Pops the current {@link Session} from its parent {@link BackendClient}.
   */
  void pop();

  /**
   * Pops the current {@link Session} from its parent {@link BackendClient} with
   * the given result.
   * 
   * @param result
   * @throws RuntimeException if the given result is null
   */
  void popWithResult(Object result);

  /**
   * Pushes the given session to the parent {@link BackendClient} of the current
   * {@link Session}.
   * 
   * @param session
   * @throws RuntimeException if the given session is null
   */
  void push(Session<C, S> session);

  /**
   * Pushes the given session to the parent {@link BackendClient} of the current
   * {@link Session}.
   * 
   * @param session
   * @return the result from the given session
   * @throws RuntimeException if the given session is null
   */
  Object pushAndGetResult(Session<C, S> session);

  /**
   * Sets the next session of the parent {@link BackendClient} of the current
   * {@link Session}. That means the current {@link Session} will
   * be popped from its parent {@link BackendClient} and the given session is
   * pushed to the parent {@link BackendClient} of the current
   * {@link Session}.
   * 
   * @param session
   * @throws RuntimeException if the given session is null
   */
  void setNext(Session<C, S> session);
}
