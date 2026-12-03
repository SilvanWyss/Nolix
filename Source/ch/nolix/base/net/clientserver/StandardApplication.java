/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.net.clientserver.BackendClient;
import ch.nolix.baseapi.net.clientserver.Session;

/**
 * @author Silvan Wyss
 * @param <C> the type of the {@link BackendClient}s of a
 *            {@link StandardApplication}
 * @param <S> the type of the application service of a
 *            {@link StandardApplication}
 */
public final class StandardApplication<C extends BackendClient<C, S>, S> extends AbstractApplication<C, S> {
  private final String name;

  private final Class<?> initialSessionClass;

  /**
   * Creates a new {@link StandardApplication} with the given name,
   * applicationService and initialSessionClass.
   * 
   * @param name
   * @param applicationService
   * @param initialSessionClass
   * @param <T>                 the type of the initial sessions of the new
   *                            {@link StandardApplication}
   */
  private <T extends Session<C, S>> StandardApplication(
    final String name,
    final S applicationService,
    final Class<T> initialSessionClass) {
    super(applicationService);

    Validator.assertThat(name).thatIsNamed(LowerCaseVariableNameCatalog.NAME).isNotBlank();
    Validator.assertThat(initialSessionClass).thatIsNamed("initial session class").isNotNull();

    this.name = name;
    this.initialSessionClass = initialSessionClass;
  }

  /**
   * @param applicationName
   * @param applicationService
   * @param initialSessionClass
   * @param <C2>                the type of the {@link BackendClient}s of the
   *                            created {@link StandardApplication}
   * @param <T>                 the type of the initial sessions of the created
   *                            {@link StandardApplication}
   * @param <S2>                the type of the given applicationService
   * @return a new {@link StandardApplication} with the given applicationName,
   *         applicationService and initialSessionClass
   */
  public static <C2 extends BackendClient<C2, S2>, T extends Session<C2, S2>, S2> //
  StandardApplication<C2, S2> //
  withNameAndApplicationServiceAndInitialSessionClass(
    final String applicationName,
    final S2 applicationService,
    final Class<T> initialSessionClass) {
    return new StandardApplication<>(applicationName, applicationService, initialSessionClass);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return name;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected Class<?> getInitialSessionClass() {
    return initialSessionClass;
  }
}
