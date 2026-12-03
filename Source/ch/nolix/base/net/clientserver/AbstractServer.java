/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.clientserver;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.foundation.util.VoidObject;
import ch.nolix.base.resourcecontrol.closecontroller.CloseController;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotContainElementException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.net.clientserver.Application;
import ch.nolix.baseapi.net.clientserver.BackendClient;
import ch.nolix.baseapi.net.clientserver.Server;
import ch.nolix.baseapi.net.clientserver.Session;
import ch.nolix.baseapi.resourcecontrol.closecontroller.ICloseController;

/**
 * A {@link AbstractServer} can contain {@link AbstractApplication}s. A
 * {@link AbstractServer} is closable.
 * 
 * @param <S> the type of a {@link AbstractServer}.
 * @author Silvan Wyss
 */
public abstract class AbstractServer<S extends AbstractServer<S>> implements Server<S> {
  private final ICloseController closeController = CloseController.forElement(this);

  private AbstractApplication<?, ?> memberDefaultApplication;

  private final ILinkedList<Application<?, ?>> applications = LinkedList.createEmpty();

  /**
   * {@inheritDoc}
   */
  @Override
  public final <C extends BackendClient<C, T>, T> S addApplication(final Application<C, T> application) {
    final var localApplication = (AbstractApplication<C, T>) application;

    localApplication.setParentServer(this);
    addApplicationToList(application);
    noteAddedApplication(application);

    return asConcrete();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <T extends Session<C, U>, C extends BackendClient<C, U>, U> S//
  addApplicationWithNameAndInitialSessionClassAndContext(
    final String applicationName,
    final Class<T> initialSessionClass,
    final U applicationService) {
    final var application = //
    StandardApplication.withNameAndApplicationServiceAndInitialSessionClass(
      applicationName,
      applicationService,
      initialSessionClass);

    return addApplication(application);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <T extends Session<C, Object>, C extends BackendClient<C, Object>> S //
  addApplicationWithNameAndInitialSessionClassAndVoidContext(
    final String name,
    final Class<T> initialSessionClass) {
    final var application = //
    StandardApplication.withNameAndApplicationServiceAndInitialSessionClass(
      name,
      new VoidObject(),
      initialSessionClass);

    return addApplication(application);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <C extends BackendClient<C, T>, T> S addDefaultApplication(final Application<C, T> defaultApplication) {
    final var localDefaultApplication = (AbstractApplication<?, ?>) defaultApplication;

    localDefaultApplication.setParentServer(this);

    addApplicationToList(localDefaultApplication);
    memberDefaultApplication = localDefaultApplication;

    noteAddedDefaultApplication(localDefaultApplication);

    return asConcrete();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <T extends Session<C, U>, C extends BackendClient<C, U>, U> S //
  addDefaultApplicationWithNameAndInitialSessionClassAndContext(
    final String name,
    final Class<T> initialSessionClass,
    final U applicationService) {
    final var defaultApplication = //
    StandardApplication.withNameAndApplicationServiceAndInitialSessionClass(
      name,
      applicationService,
      initialSessionClass);

    return addDefaultApplication(defaultApplication);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final <T extends Session<C, Object>, C extends BackendClient<C, Object>> S//
  addDefaultApplicationWithNameAndInitialSessionClassAndVoidContext(
    final String name,
    final Class<T> initialSessionClass) {
    final var defaultApplication = //
    StandardApplication.withNameAndApplicationServiceAndInitialSessionClass(
      name,
      new VoidObject(),
      initialSessionClass);

    // Calls other method.
    return addDefaultApplication(defaultApplication);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void clear() {
    getStoredApplications().forEach(this::removeApplication);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean containsApplicationWithName(final String name) {
    return applications.containsMatching(a -> a.hasName(name));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean containsDefaultApplication() {
    return memberDefaultApplication != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final Application<?, ?> getStoredApplicationByName(final String name) {
    return applications.getStoredFirst(a -> a.hasName(name));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final Application<?, ?> getStoredApplicationByUrlName(final String urlName) {
    return applications.getStoredFirst(a -> a.getUrlName().equals(urlName));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<? extends Application<?, ?>> getStoredApplications() {
    return applications;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ICloseController getStoredCloseController() {
    return closeController;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final AbstractApplication<?, ?> getStoredDefaultApplication() {
    assertContainsDefaultApplication();

    return memberDefaultApplication;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasClientConnected() {
    return applications.containsMatching(Application::hasClientConnected);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isEmpty() {
    return getStoredApplications().isEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void noteClose() {
    // Does nothing.
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void removeApplicationByName(final String name) {
    final var application = getStoredApplicationByName(name);

    removeApplication(application);
  }

  /**
   * @return the current {@link AbstractServer}
   */
  protected abstract S asConcrete();

  /**
   * Notes that the given application has been added to the current
   * {@link AbstractServer}.
   * 
   * @param application
   */
  protected abstract void noteAddedApplication(Application<?, ?> application);

  /**
   * Notes that the given defaultApplication has been added to the current
   * {@link AbstractServer}.
   * 
   * @param defaultApplication
   */
  protected abstract void noteAddedDefaultApplication(AbstractApplication<?, ?> defaultApplication);

  /**
   * Notes that the given application has been removed fromt the current
   * {@link AbstractServer}.
   * 
   * @param application
   */
  protected abstract void noteRemovedApplication(Application<?, ?> application);

  /**
   * Adds the given application to the list of {@link AbstractApplication}s of the
   * current {@link AbstractServer}.
   * 
   * @param application
   * @throws RuntimeException if the current {@link AbstractServer} contains
   *                          already a {@link AbstractApplication} with the same
   *                          name as one of the given applications
   */
  private void addApplicationToList(final Application<?, ?> application) {
    assertDoesNotContainApplicationWithName(application.getName());

    // Adds the given application to the list of Applications of the current
    // BaseServer.
    applications.addAtEnd(application);
  }

  /**
   * @throws ArgumentDoesNotHaveAttributeException if the current
   *                                               {@link AbstractServer} does not
   *                                               contain a default
   *                                               {@link AbstractApplication}
   */
  private void assertContainsDefaultApplication() {
    if (!containsDefaultApplication()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "default Application");
    }
  }

  /**
   * @param name
   * @throws RuntimeException if the current {@link AbstractServer} contains
   *                          already a {@link AbstractApplication} with the same
   *                          name as one of the given applications
   */
  private void assertDoesNotContainApplicationWithName(final String name) {
    if (containsApplicationWithName(name)) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        this,
        "contains already an Application with the name '" + name + "'");
    }
  }

  /**
   * Removes the given application from the current {@link AbstractServer}
   * 
   * @param application
   * @throws ArgumentDoesNotContainElementException if the current
   *                                                {@link AbstractServer} does
   *                                                not contain the given
   *                                                application
   */
  private void removeApplication(final Application<?, ?> application) {
    applications.removeStrictlyFirstOccurrenceOf(application);

    if (application == memberDefaultApplication) {
      memberDefaultApplication = null;
    }

    noteRemovedApplication(application);
  }
}
