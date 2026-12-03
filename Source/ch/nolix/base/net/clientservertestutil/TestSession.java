/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientservertestutil;

import ch.nolix.base.net.clientserver.AbstractApplication;
import ch.nolix.base.net.clientserver.AbstractBackendClient;
import ch.nolix.base.net.clientserver.AbstractSession;
import ch.nolix.base.validation.validator.Validator;

/**
 * @author Silvan Wyss
 * @param <C> the type of the parent {@link AbstractBackendClient} of a
 *            {@link TestSession}.
 * @param <S> the type of the application service of the parent
 *            {@link AbstractApplication} of the parent
 *            {@link AbstractBackendClient} of a {@link TestSession}.
 */
public final class TestSession<C extends AbstractBackendClient<C, S>, S> extends AbstractSession<C, S> {
  private final Class<?> clientClass;

  /**
   * Creates a new {@link TestSession} with the given clientClass.
   * 
   * @param clientClass
   */
  private TestSession(final Class<?> clientClass) {
    Validator.assertThat(clientClass).thatIsNamed("client class").isNotNull();

    this.clientClass = clientClass;
  }

  /**
   * @param clientClass
   * @param <C2>        the type of the {@link AbstractBackendClient} of the
   *                    created {@link TestSession}
   * @param <S2>        the type of the application service of the created
   *                    {@link TestSession}
   * @return a new {@link TestSession} for the given clientClass
   */
  public static <C2 extends AbstractBackendClient<C2, S2>, S2> TestSession<C2, S2> withClientClass(
    final Class<C2> clientClass) {
    return new TestSession<>(clientClass);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Class<?> getClientClass() {
    return clientClass;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void refresh() {
    // Does nothing.
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void fullInitialize() {
    // Does nothing.
  }
}
