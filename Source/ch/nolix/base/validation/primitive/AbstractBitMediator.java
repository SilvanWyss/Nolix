/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.validation.primitive.IBitMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBitMediator extends AbstractMediator implements IBitMediator {
  private final boolean argument;

  /**
   * Creates a new {@link AbstractBitMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractBitMediator(final boolean argument) {
    this.argument = argument;
  }

  /**
   * Creates a new {@link AbstractBitMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractBitMediator(final boolean argument, final String argumentName) {
    super(argumentName);

    this.argument = argument;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isCleared() {
    if (argument) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        argument,
        getArgumentName(),
        "is not cleared");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isSet() {
    if (!argument) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(argument, getArgumentName(), "is not set");
    }
  }
}
