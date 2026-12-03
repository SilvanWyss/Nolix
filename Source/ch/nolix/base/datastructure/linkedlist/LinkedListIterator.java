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
   * Creates a new {@link LinkedListIterator} with the given optionalFirstNode.
   * The given optionalFirstNode can be null.
   * 
   * @param optionalFirstNode
   */
  private LinkedListIterator(final ILinkedListNode<E> optionalFirstNode) {
    nextNode = optionalFirstNode;
  }

  /**
   * @param optionalFirstNode
   * @param <T>               the type of the elements of the
   *                          {@link LinkedListNode}s
   * @return a new {@link LinkedListIterator} that starts at the given
   *         optionalFirstNode
   */
  public static <T> LinkedListIterator<T> withNullableFirstNode(final ILinkedListNode<T> optionalFirstNode) {
    return new LinkedListIterator<>(optionalFirstNode);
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

  /**
   * @throws NoSuchElementException if the current {@link LinkedListIterator}
   *                                does not have a next element
   */
  private void assertHasNext() throws NoSuchElementException {
    if (!hasNext()) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.NEXT_ELEMENT)
        .toNoSuchElementException();
    }
  }

  /**
   * @return the next element of the current {@link LinkedListIterator} for the
   *         case that the current {@link LinkedListIterator} has a next element
   */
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
