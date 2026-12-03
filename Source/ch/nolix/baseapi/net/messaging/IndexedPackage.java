/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.messaging;

/**
 * @author Silvan Wyss
 * @param <C> the type of the content of a {@link IndexedPackage}.
 */
public interface IndexedPackage<C> {
  /**
   * @return the index of the current {@link IndexedPackage}
   */
  int getIndex();

  /**
   * @return the content of the current {@link IndexedPackage}
   */
  C getStoredContent();

  /**
   * @param index
   * @return true if the current {@link IndexedPackage} has the given
   *         index, false otherwise
   */
  boolean hasIndex(int index);
}
