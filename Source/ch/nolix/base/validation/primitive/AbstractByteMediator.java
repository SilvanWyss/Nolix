/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

import ch.nolix.base.validation.base.AbstractMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnequalArgumentException;
import ch.nolix.baseapi.validation.primitive.IByteMediator;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractByteMediator extends AbstractMediator implements IByteMediator {
  private final byte argument;

  /**
   * Creates a new {@link AbstractByteMediator} with the given argument.
   * 
   * @param argument
   */
  protected AbstractByteMediator(final byte argument) {
    this.argument = argument;
  }

  /**
   * Creates a new {@link AbstractByteMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  protected AbstractByteMediator(final byte argument, final String argumentName) {
    super(argumentName);

    this.argument = argument;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualTo(final byte value) {
    if (argument != value) {
      throw UnequalArgumentException.forArgumentAndArgumentNameAndValue(argument, getArgumentName(), value);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void isEqualTo(final int value) {
    if (argument != value) {
      throw UnequalArgumentException.forArgumentAndArgumentNameAndValue(argument, getArgumentName(), value);
    }
  }

  /**
   * @return the argument of the current {@link AbstractByteMediator}
   */
  protected final byte getArgument() {
    return argument;
  }
}
