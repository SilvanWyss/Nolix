/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.primitive;

/**
 * @author Silvan Wyss
 */
public interface ByteMediator {
  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link ByteMediator} does not equal the
   *                          given value
   */
  void isEqualTo(byte value);

  /**
   * @param value
   * @throws RuntimeException if the argument of the current
   *                          {@link ByteMediator} does not equal the
   *                          given value
   */
  void isEqualTo(int value);
}
