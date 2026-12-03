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
public final class BooleanMediator extends AbstractMediator implements IBooleanMediator {
  private final boolean argument;

  /**
   * Creates a new {@link BooleanMediator} with the given argument.
   * 
   * @param argument
   */
  private BooleanMediator(final boolean argument) {
    this.argument = argument;
  }

  /**
   * @param argument
   * @return a new {@link BooleanMediator} for the given argument
   */
  public static BooleanMediator forArgument(final boolean argument) {
    return new BooleanMediator(argument);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void is(final boolean value) { // NOSONAR: The parameter is a boolean.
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
  public void isFalse() {
    if (argument) {
      throw InvalidArgumentException.forArgument(argument);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void isTrue() {
    if (!argument) {
      throw InvalidArgumentException.forArgument(argument);
    }
  }
}
