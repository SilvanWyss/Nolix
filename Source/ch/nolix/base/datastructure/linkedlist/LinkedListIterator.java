/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.linkedlist;

import java.util.NoSuchElementException;

import ch.nolix.baseapi.datastructure.copyableiterator.CopyableIterator;
import ch.nolix.baseapi.datastructure.linkedlist.ILinkedListNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <E> the type of the elements of a {@link LinkedListIterator}.
 */
final class LinkedListIterator<E> implements CopyableIterator<E> {
  private ILinkedListNode<E> nextNode;

  /**
   * Creates a new {@link LinkedListIterator} with the given nullableFirstNode.
   * The given nullableFirstNode can be null.
   * 
   * @param nullableFirstNode
   */
  private LinkedListIterator(final ILinkedListNode<E> nullableFirstNode) {
    nextNode = nullableFirstNode;
  }

  /**
   * @param nullableFirstNode
   * @param <T>               the type of the elements of the
   *                          {@link LinkedListNode}s
   * @return a new {@link LinkedListIterator} that starts at the given
   *         nullableFirstNode
   */
  public static <T> LinkedListIterator<T> withNullableFirstNode(final ILinkedListNode<T> nullableFirstNode) {
    return new LinkedListIterator<>(nullableFirstNode);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public CopyableIterator<E> getCopy() {
    return withNullableFirstNode(nextNode);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasNext() {
    return nextNode != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E next() {
    assertHasNext();

    return nextWhenHasNext();
  }

  private void assertHasNext() throws NoSuchElementException {
    if (!hasNext()) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.NEXT_ELEMENT)
        .toNoSuchElementException();
    }
  }

  private E nextWhenHasNext() {
    final var element = nextNode.getElement();

    if (nextNode.hasNextNode()) {
      nextNode = nextNode.getNextNode();
    } else {
      nextNode = null;
    }

    return element;
  }
}
