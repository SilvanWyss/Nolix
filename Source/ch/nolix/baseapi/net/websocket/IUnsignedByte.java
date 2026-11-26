/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.websocket;

/**
 * @author Silvan Wyss
 */
public interface IUnsignedByte {
  /**
   * @param index
   * @return the bit at the given index from the current {@link IUnsignedByte}
   */
  boolean getBitAt(int index);

  /**
   * @param index
   * @return the bit at the given index from the current {@link IUnsignedByte} as
   *         int
   */
  int getBitAtAsInt(int index);

  /**
   * @return the current {@link IUnsignedByte} as byte
   */
  byte toByte();

  /**
   * @return the current {@link IUnsignedByte} as int
   */
  int toInt();
}
