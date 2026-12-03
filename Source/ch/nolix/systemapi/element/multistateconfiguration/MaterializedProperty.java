/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.element.multistateconfiguration;

import java.util.Optional;

/**
 * @author Silvan Wyss
 * @param <S> the type of the state of the
 *            {@link MultiStateConfiguration} of a
 *            {@link MaterializedProperty}.
 * @param <V> the type of the values of a {@link MaterializedProperty}.
 */
public interface MaterializedProperty<S extends Enum<S>, V> {
  /**
   * @param state
   * @return the {@link ValueStoringState} of the current
   *         {@link MaterializedProperty} for the given state
   */
  ValueStoringState getAssignmentTypeForState(S state);

  /**
   * @param state
   * @return a {@link Optional} with the value of the current
   *         {@link MaterializedProperty} for the given state if the
   *         current {@link MaterializedProperty} has a value for the
   *         given state, an empty {@link Optional} otherwise
   */
  Optional<V> getOptionalValueOfState(S state);

  /**
   * @param state
   * @return the value of the current {@link MaterializedProperty} for the
   *         given state
   * @throws RuntimeException if the current {@link MaterializedProperty}
   *                          does not have a value for the given state
   */
  V getValueOfState(S state);

  /**
   * @param state
   * @return the value of the current {@link MaterializedProperty} when
   *         its parent element has the given state
   */
  V getValueWhenHasState(S state);

  /**
   * @return true if the current {@link MaterializedProperty} has a setter
   *         method, false otherwise
   */
  boolean hasSetterMethod();

  /**
   * @param state
   * @return true if the current {@link MaterializedProperty} has a value
   *         for the given state, false otherwise
   */
  boolean hasValueForState(S state);

  /**
   * @param state
   * @return true if the current {@link MaterializedProperty} has a value
   *         or is defined as empty for the given state, false otherwise
   */
  boolean hasValueOrIsEmptyForState(S state);

  /**
   * Sets the current {@link MaterializedProperty} undefined for the given
   * state.
   * 
   * @param state
   */
  void setUndefinedForState(S state);

  /**
   * Sets the given value for the given state to the current
   * {@link MaterializedProperty}.
   * 
   * @param state
   * @param value
   */
  void setValueForState(S state, V value);
}
