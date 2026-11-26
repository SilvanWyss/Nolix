/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.element.multistateconfiguration;

/**
 * @author Silvan Wyss
 * @param <V> the type of the value of a {@link IStateProperty}.
 */
public interface IStateProperty<V> {
  /**
   * @return the {@link ValueStoringState} of the current {@link IStateProperty}
   */
  ValueStoringState getAssignmentType();

  /**
   * @return the value of the current {@link IStateProperty}
   * @throws RuntimeException if the current {@link IStateProperty} does not have
   *                          a value
   */
  V getValue();

  /**
   * @return true if the current {@link IStateProperty} has a value, false
   *         otherwise
   */
  boolean hasValue();

  /**
   * @return true if the current {@link IStateProperty} has a value or defines to
   *         be empty, false otherwise
   */
  boolean hasValueOrDefinesEmpty();

  /**
   * Sets the current {@link IStateProperty} empty.
   */
  void setEmpty();

  /**
   * Sets the current {@link IStateProperty} forwarding.
   */
  void setForwarding();

  /**
   * Sets the given value to the current {@link IStateProperty}.
   * 
   * @param value
   */
  void setValue(V value);
}
