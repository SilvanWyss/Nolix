/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.clientserver;

/**
 * @author Silvan Wyss
 * @param <C> the type of the parent {@link BackendClient} of a
 *            {@link IBackendClientSessionManager}.
 * @param <S> the type of the application service of the parent
 *            {@link Application} of the parent {@link BackendClient} of a
 *            {@link IBackendClientSessionManager}.
 */
public interface IBackendClientSessionManager<C extends BackendClient<C, S>, S> {
  /**
   * @return true if the current {@link IBackendClientSessionManager} contains a
   *         current session, false otherwise
   */
  boolean containsCurrentSession();

  /**
   * @return true if the current {@link IBackendClientSessionManager} contains a
   *         session after its current session, false otherwise
   */
  boolean containsNextSession();

  /**
   * @return true if the current {@link IBackendClientSessionManager} contains a
   *         session before its current session, false otherwise
   */
  boolean containsPreviousSession();

  /**
   * @return true if the current session of the current
   *         {@link IBackendClientSessionManager} is its top session, false
   *         otherwise
   */
  boolean currentSessionIsTopSession();

  /**
   * @return the number of sessions on the session stack of the current
   *         {@link IBackendClientSessionManager}
   */
  int getSessionStackSize();

  /**
   * Waits a limited time until the current {@link IBackendClientSessionManager}
   * contains a current session.
   * 
   * @return the current session of the current
   *         {@link IBackendClientSessionManager}
   * @throws RuntimeException if the current {@link IBackendClientSessionManager}
   *                          does not contain a current session after the waiting
   *                          time
   */
  Session<C, S> getStoredCurrentSession();

  /**
   * Pops the current session of the current {@link IBackendClientSessionManager}.
   * Closes the client of the current {@link IBackendClientSessionManager} or
   * reinitializes the new current session.
   */
  void popCurrentSession();

  /**
   * Pops the current session of the current {@link IBackendClientSessionManager}
   * and forwards the given result to the session that has pushed it.
   * 
   * @param result
   */
  void popCurrentSessionAndForwardGivenResult(Object result);

  /**
   * Pushes the given session on the current {@link IBackendClientSessionManager}
   * and initializes it.
   * 
   * @param session
   * @throws RuntimeException if the given session is null or not of the required
   *                          implementation type
   */
  void pushSession(Session<C, S> session);

  /**
   * Pushes the given session on the current {@link IBackendClientSessionManager}
   * and waits until the given session has been popped.
   * 
   * @param session
   * @param <R>     the type of the result of the given session
   * @return the result of the given session
   * @throws RuntimeException if the given session is null or not of the required
   *                          implementation type
   * @throws RuntimeException if the client of the current
   *                          {@link IBackendClientSessionManager} is closed when
   *                          the given session has been popped
   */
  <R> R pushSessionAndGetResult(Session<C, S> session);

  /**
   * Replaces the current session of the current
   * {@link IBackendClientSessionManager} by the given session.
   * 
   * @param session
   */
  void setCurrentSession(Session<C, S> session);
}
