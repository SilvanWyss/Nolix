/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.primitive;

/**
 * @author Silvan Wyss
 */
public final class ByteMediator extends AbstractByteMediator {
  /**
   * Creates a new {@link ByteMediator} with the given argument.
   * 
   * @param argument
   */
  private ByteMediator(final byte argument) {
    super(argument);
  }

  /**
   * Creates a new {@link ByteMediator} with the given argument and
   * argumentName.
   * 
   * @param argument
   * @param argumentName
   */
  private ByteMediator(final byte argument, final String argumentName) {
    super(argument, argumentName);
  }

  /**
   * @param argument
   * @return a new {@link ByteMediator} for the given argument
   */
  public static ByteMediator forArgument(final byte argument) {
    return new ByteMediator(argument);
  }

  /**
   * @param argument
   * @param argumentName
   * @return a new {@link ByteMediator} for the given argument with the given
   *         argumentName
   */
  public static ByteMediator forArgumentAndArgumentName(final byte argument, final String argumentName) {
    return new ByteMediator(argument, argumentName);
  }
}
