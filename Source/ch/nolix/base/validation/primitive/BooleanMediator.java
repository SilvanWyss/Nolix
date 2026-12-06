/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

/**
 * @author Silvan Wyss
 */
public final class BooleanMediator extends AbstractBooleanMediator {
  /**
   * Creates a new {@link BooleanMediator} with the given argument.
   * 
   * @param argument
   */
  private BooleanMediator(final boolean argument) {
    super(argument);
  }

  /**
   * Creates a new {@link BooleanMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  private BooleanMediator(final boolean argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @param argument
   * @return a new {@link BooleanMediator} for the given argument
   */
  public static BooleanMediator forArgument(final boolean argument) {
    return new BooleanMediator(argument);
  }

  /**
   * @param argument
   * @param argumentName
   * @return a new {@link BooleanMediator} for the given argument with the given
   *         argumentName
   */
  public static BooleanMediator forArgumentAndArgumentName(final boolean argument, final String argumentName) {
    return new BooleanMediator(argument, argumentName);
  }
}
