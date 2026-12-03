/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.element.multistateconfiguration;

/**
 * @author Silvan Wyss
 * @param <S> the type of the states of a {@link INonCascadingProperty}.
 */
public interface INonCascadingProperty<S extends Enum<S>> {
  /**
   * Sets the current {@link INonCascadingProperty} empty for the given state.
   * 
   * @param state
   */
  void setEmptyForState(S state);
}
