/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.programcontrol.flowcontrol.FlowController;
import ch.nolix.base.resourcecontrol.resourcevalidator.ResourceValidator;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.net.clientserver.IBackendClientSessionManager;
import ch.nolix.baseapi.net.clientserver.Session;

/**
 * @author Silvan Wyss
 * @param <C> the type of the parent {@link AbstractBackendClient} of a
 *            {@link BackendClientSessionManager}.
 * @param <S> the type of the application service of the parent
 *            {@link AbstractApplication} of the parent
 *            {@link AbstractBackendClient} of a
 *            {@link BackendClientSessionManager}.
 */
public final class BackendClientSessionManager<C extends AbstractBackendClient<C, S>, S>
implements IBackendClientSessionManager<C, S> {
  private static final int MAX_WAIT_TIME_FOR_SESSION_IN_MILLISECONDS = 10_000;

  private final C parentClient;

  private AbstractSession<C, S> currentSession;

  private final LinkedList<AbstractSession<C, S>> sessionStack = LinkedList.createEmpty();

  /**
   * Creates a new {@link BackendClientSessionManager} with the given
   * parentClient.
   * 
   * @param parentClient
   */
  private BackendClientSessionManager(final C parentClient) {
    // Asserts that the given parentClient is not null.
    Validator.assertThat(parentClient).thatIsNamed("parent client").isNotNull();

    // Sets the parentClient of the current ClientSessionManager.
    this.parentClient = parentClient;
  }

  /**
   * @param client
   * @param <C2>   the type of the given client
   * @param <S2>   the type of the application service of the given client
   * @return a new {@link BackendClientSessionManager} for the given client
   */
  public static <C2 extends AbstractBackendClient<C2, S2>, S2> BackendClientSessionManager<C2, S2> forClient(
    final C2 client) {
    return new BackendClientSessionManager<>(client);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsCurrentSession() {
    return currentSession != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsNextSession() {
    return containsCurrentSession() && getSessionStackSize() > getCurrentSessionIndex();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsPreviousSession() {
    return containsCurrentSession() && getCurrentSessionIndex() > 1;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean currentSessionIsTopSession() {
    return containsCurrentSession() && getStoredCurrentSession() == getStoredTopSession();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getSessionStackSize() {
    return sessionStack.getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public AbstractSession<C, S> getStoredCurrentSession() {
    FlowController
      .forMaxMilliseconds(MAX_WAIT_TIME_FOR_SESSION_IN_MILLISECONDS)
      .waitUntil(this::containsCurrentSession);

    assertContainsCurrentSession();

    return currentSession;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void popCurrentSession() {
    popCurrentSessionFromStack();
    closeClientOrReinitializeCurrentSession();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void popCurrentSessionAndForwardGivenResult(final Object result) {
    getStoredCurrentSession().setResult(result);
    popCurrentSessionFromStack();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void pushSession(final Session<C, S> session) {
    final var localSession = (AbstractSession<C, S>) session;

    localSession.setParentClient(parentClient);
    sessionStack.addAtEnd(localSession);
    currentSession = localSession;
    initializeSession(session);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public <R> R pushSessionAndGetResult(final Session<C, S> session) {
    pushSession(session);

    FlowController.waitUntil(() -> (parentClient.isClosed() || !session.belongsToClient()));

    ResourceValidator.assertIsOpen(parentClient);

    final var localSession = (AbstractSession<C, S>) session;

    return (R) localSession.getStoredResult();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setCurrentSession(final Session<C, S> session) {
    popCurrentSessionFromStack();
    pushSession(session);
  }

  /**
   * @throws RuntimeException if the current {@link BackendClientSessionManager}
   *                          does not contain a current session
   */
  private void assertContainsCurrentSession() {
    if (!containsCurrentSession()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "current Session");
    }
  }

  /**
   * @throws RuntimeException if the current {@link BackendClientSessionManager}
   *                          does not contain a current session that is its top
   *                          session
   */
  private void assertContainsCurrentSessionAsTopSession() {
    assertContainsCurrentSession();

    if (!currentSessionIsTopSession()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredCurrentSession(),
        "current Session",
        "is not the top Session");
    }
  }

  /**
   * Closes the parent client of the current {@link BackendClientSessionManager}
   * if it does not contain a current session, reinitializes its current session
   * otherwise.
   */
  private void closeClientOrReinitializeCurrentSession() {
    if (!containsCurrentSession()) {
      parentClient.close();
    } else {
      initializeSession(getStoredCurrentSession());
    }
  }

  /**
   * @return the 1-based index of the current session of the current
   *         {@link BackendClientSessionManager}
   */
  private int getCurrentSessionIndex() {
    return sessionStack.getOneBasedIndexOfFirstOccurrenceOf(getStoredCurrentSession());
  }

  /**
   * @return the top session of the current {@link BackendClientSessionManager}
   */
  private Session<C, S> getStoredTopSession() {
    return sessionStack.getStoredLast();
  }

  /**
   * Initializes the given session if the parent client of the current
   * {@link BackendClientSessionManager} is open.
   * 
   * @param session
   */
  private void initializeSession(final Session<C, S> session) {
    // Check if the parentClient is open because it could be closed before.
    if (parentClient.isOpen()) {
      final var localSession = (AbstractSession<C, S>) session;

      localSession.fullInitialize();
    }

    /*
     * Check if the parentClient is open because it could be closed by the
     * fullInitialize method. Checks if the session belongs to a Client because it
     * could be popped from the Client by the fullInitialize method.
     */
    if (parentClient.isOpen() && session.belongsToClient()) {
      session.refresh();
    }
  }

  /**
   * Pops the current session from the session stack of the current
   * {@link BackendClientSessionManager}.
   * 
   * @throws RuntimeException if the current {@link BackendClientSessionManager}
   *                          does not contain a current session that is its top
   *                          session
   */
  private void popCurrentSessionFromStack() {
    assertContainsCurrentSessionAsTopSession();

    popCurrentSessionFromStackWhenContainsCurrentSessionAsTopSession();
  }

  /**
   * Pops the current session from the session stack of the current
   * {@link BackendClientSessionManager} for the case that the current session
   * is the top session.
   */
  private void popCurrentSessionFromStackWhenContainsCurrentSessionAsTopSession() {
    popTopSessionFromSessionStackWhenContainsCurrentSessionAsTopSession();
    setOrClearCurrentSessionAccordingToSessionStack();
  }

  /**
   * Pops the top session from the session stack of the current
   * {@link BackendClientSessionManager} for the case that the current session
   * is the top session.
   */
  private void popTopSessionFromSessionStackWhenContainsCurrentSessionAsTopSession() {
    final var topSession = sessionStack.removeAndGetStoredLast();

    topSession.removeParentClient();
  }

  /**
   * Sets the current session of the current {@link BackendClientSessionManager}
   * to the top session of its session stack or clears it if the session stack
   * is empty.
   */
  private void setOrClearCurrentSessionAccordingToSessionStack() {
    if (sessionStack.isEmpty()) {
      currentSession = null;
    } else {
      currentSession = sessionStack.getStoredLast();
    }
  }
}
