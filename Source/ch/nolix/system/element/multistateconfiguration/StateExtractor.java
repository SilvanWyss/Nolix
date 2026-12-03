/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.element.multistateconfiguration;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;

final class StateExtractor<S extends Enum<S>> {
  /**
   * @param stateClass
   * @return new {@link State}s from the given stateClass
   */
  public ExtendedIterable<State<S>> createStatesFromStateClass(final Class<S> stateClass) {
    return createStatesFromStateEnumValues(stateClass.getEnumConstants());
  }

  /**
   * @param state
   * @return new {@link State}s from the class of the given state
   */
  @SuppressWarnings("unchecked")
  public ExtendedIterable<State<S>> createStatesFromState(final S state) {
    return createStatesFromStateClass((Class<S>) state.getClass());
  }

  /**
   * @param stateEnumValues
   * @return new states from the given stateEnumValues
   */
  private ExtendedIterable<State<S>> createStatesFromStateEnumValues(final S[] stateEnumValues) {
    final ILinkedList<State<S>> states = LinkedList.createEmpty();

    var i = 0;
    for (final var v : stateEnumValues) {
      states.addAtEnd(State.withQualifyingPrefixAndIndexAndEnumValue(v.name(), i, v));

      i++;
    }

    return states;
  }
}
