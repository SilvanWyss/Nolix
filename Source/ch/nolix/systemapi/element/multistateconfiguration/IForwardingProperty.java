/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.element.multistateconfiguration;

/**
 * @author Silvan Wyss
 * @param <S> the type of the states of a {@link IForwardingProperty}.
 * @param <V> the type of the values of a {@link IForwardingProperty}.
 */
public interface IForwardingProperty<S extends Enum<S>, V> {
  /**
   * Sets the given value for the given state to the properties the current
   * {@link IForwardingProperty} forwards to.
   * 
   * @param state
   * @param value
   */
  void setValueForState(S state, V value);
}
