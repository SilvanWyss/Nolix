/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

import java.lang.reflect.Modifier;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <T> the type a {@link AbstractTypeMediator} is for.
 */
public abstract class AbstractTypeMediator<T> extends AbstractObjectMediator<Class<T>> {
  /**
   * Creates a new {@link AbstractTypeMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractTypeMediator(final Class<T> argument) {
    super(argument, LowerCaseVariableNameCatalog.TYPE);
  }

  /**
   * Creates a new {@link AbstractTypeMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractTypeMediator(final Class<T> argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not abstract
   */
  public final void isAbstract() {
    isNotNull();

    if (!Modifier.isAbstract(getStoredArgument().getModifiers())) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not abstract");
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not a class
   */
  public final void isClass() {
    isNotNull();

    if (getStoredArgument().isInterface()
    || getStoredArgument().isEnum()
    || getStoredArgument().isArray()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not a class");
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not concrete
   */
  public final void isConcrete() {
    isNotNull();

    if (Modifier.isAbstract(getStoredArgument().getModifiers())) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not concrete");
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not an enum
   */
  public final void isEnum() {
    isNotNull();

    if (!getStoredArgument().isEnum()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not an enum");
    }
  }

  /**
   * @param paramInterface
   * @throws RuntimeException if the given paramInterface is null or not an
   *                          interface
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not a class
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} does not implement the
   *                          given paramInterface
   */
  public final void isImplementing(final Class<?> paramInterface) {
    TypeMediator.forArgumentAndArgumentName(paramInterface, LowerCaseVariableNameCatalog.TYPE).isInterface();

    isClass();

    if (!paramInterface.isAssignableFrom(getStoredArgument())) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not implement " + paramInterface.getName());
    }
  }

  /**
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is null or not an
   *                          interface
   */
  public final void isInterface() {
    isNotNull();

    if (!getStoredArgument().isInterface()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not an interface");
    }
  }

  /**
   * @param type
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is not a sub type of
   *                          the given type
   */
  public final void isSubTypeOf(final Class<?> type) {
    if (!type.isAssignableFrom(getStoredArgument())
    || getStoredArgument().isAssignableFrom(type)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not a sub type of " + type.getName());
    }
  }

  /**
   * @param type
   * @throws RuntimeException if the argument of the current
   *                          {@link AbstractTypeMediator} is not a super type of
   *                          the given type
   */
  public final void isSuperTypeOf(final Class<?> type) {
    if (!getStoredArgument().isAssignableFrom(type)
    || type.isAssignableFrom(getStoredArgument())) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is not a super type of " + type.getName());
    }
  }
}
