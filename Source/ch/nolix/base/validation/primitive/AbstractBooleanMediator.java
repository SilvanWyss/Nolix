/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.validation.primitive.IBooleanMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBooleanMediator extends AbstractMediator implements IBooleanMediator {
  private final boolean argument;

  /**
   * Creates a new {@link AbstractBooleanMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractBooleanMediator(final boolean argument) {
    this.argument = argument;
  }

  /**
   * Creates a new {@link AbstractBooleanMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractBooleanMediator(final boolean argument, final String argumentName) {
    super(argumentName);

    this.argument = argument;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void is(final boolean value) { // NOSONAR: The parameter is a boolean.
    if (value) {
      isTrue();
    } else {
      isFalse();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isFalse() {
    if (argument) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(argument, getArgumentName(), "is true");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isTrue() {
    if (!argument) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(argument, getArgumentName(), "is false");
    }
  }

  /**
   * @return the argument of the current {@link AbstractBooleanMediator}
   */
  protected final boolean getArgument() {
    return argument;
  }
}
