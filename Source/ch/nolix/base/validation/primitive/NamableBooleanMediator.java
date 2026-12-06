/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

/**
 * @author Silvan Wyss
 */
public final class NamableBooleanMediator extends AbstractBooleanMediator {
  /**
   * Creates a new {@link NamableBooleanMediator} with the given argument.
   * 
   * @param argument
   */
  private NamableBooleanMediator(final boolean argument) {
    super(argument);
  }

  /**
   * @param argument
   * @return a new {@link NamableBooleanMediator} for the given argument
   */
  public static NamableBooleanMediator forArgument(final boolean argument) {
    return new NamableBooleanMediator(argument);
  }

  /**
   * @param argumentName
   * @return a new {@link BooleanMediator} for the argument of the current
   *         {@link NamableBooleanMediator} with the given argumentName
   */
  public BooleanMediator thatIsNamed(final String argumentName) {
    return BooleanMediator.forArgumentAndArgumentName(getArgument(), argumentName);
  }
}
