/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.object;

import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.EmptyArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NegativeArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NonEmptyArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.validation.object.IStringMediator;

/**
 * A {@link AbstractStringMediator} is a {@link AbstractMediator} for an
 * argument that is a {@link String}. A {@link AbstractStringMediator} is not
 * mutable.
 * 
 * @author Silvan Wyss
 */
public abstract class AbstractStringMediator extends AbstractObjectMediator<String> implements IStringMediator {
  /**
   * Creates a new {@link AbstractStringMediator} for the given argument.
   * 
   * @param argument
   */
  protected AbstractStringMediator(final String argument) {
    super(argument);
  }

  /**
   * Creates a new {@link AbstractStringMediator} for the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   * @throws RuntimeException if the given argumentName is null or blank
   */
  protected AbstractStringMediator(final String argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void hasLength(final int length) {
    // Asserts that the given length is not negative.
    if (length < 0) {
      throw NegativeArgumentException.forArgumentAndArgumentName(length, LowerCaseVariableNameCatalog.LENGTH);
    }

    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator does not have the
    // given length.
    if (getStoredArgument().length() != length) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not have the length " + length);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEmpty() {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator is not empty.
    if (!getStoredArgument().isEmpty()) {
      throw NonEmptyArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotBlank() {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the the argument of the current StringMediator is not blank.
    if (getStoredArgument().isBlank()) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is blank");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotEmpty() {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator is not empty.
    if (getStoredArgument().isEmpty()) {
      throw EmptyArgumentException.forArgumentAndArgumentName(getStoredArgument(), getArgumentName());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotLongerThan(final int maxLength) {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator is not longer than
    // the given max length says.
    if (getStoredArgument().length() > maxLength) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "is longer than " + maxLength);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isNotShorterThan(final int minLength) {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator is not shorter than
    // the given min length says.
    if (getStoredArgument().length() < minLength) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "has the length " + getStoredArgument().length() + " and is therefore shorter than " + minLength);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void matches(final String regularExpression) {
    // Asserts that the argument of the current StringMediator is not null.
    isNotNull();

    // Asserts that the argument of the current StringMediator matches the given
    // regularExpression.
    if (!getStoredArgument().matches(regularExpression)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not match the regular expression '" + regularExpression + "'");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void startsWith(final String prefix) {
    isNotNull();

    if (!getStoredArgument().startsWith(prefix)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        getStoredArgument(),
        getArgumentName(),
        "does not start with the prefix '" + prefix + "'");
    }
  }
}
