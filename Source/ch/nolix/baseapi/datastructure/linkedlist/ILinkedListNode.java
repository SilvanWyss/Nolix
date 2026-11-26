/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.datastructure.linkedlist;

import java.util.function.Predicate;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;

/**
 * @author Silvan Wyss
 * @param <E> the type of the element of a {@link ILinkedListNode}.
 */
public interface ILinkedListNode<E> {
  /**
   * @param element
   * @return true if the current {@link ILinkedListNode} contains the given
   *         element, false otherwise
   */
  boolean contains(Object element);

  /**
   * @param selector
   * @return true if the current {@link ILinkedListNode} contains an element the
   *         given selector selects, false otherwise
   */
  boolean contains(Predicate<E> selector);

  /**
   * @return the element of the current {@link ILinkedListNode}
   */
  E getElement();

  /**
   * @return the next node of the current {@link ILinkedListNode}
   * @throws RuntimeException if the current {@link ILinkedListNode} does not have
   *                          a next node
   */
  ILinkedListNode<E> getNextNode();

  /**
   * @return true if the current {@link ILinkedListNode} has a next node, false
   *         otherwise
   */
  boolean hasNextNode();

  /**
   * Removes the next node of the current {@link ILinkedListNode}.
   */
  void removeNextNode();

  /**
   * Sets the element of the current {@link ILinkedListNode}.
   * 
   * @param element
   * @throws RuntimeException if the given element is null
   */
  void setElement(E element);

  /**
   * Sets the next node of the current {@link ILinkedListNode}.
   * 
   * @param nextNode
   * @throws RuntimeException if the given next node is null
   */
  void setNextNode(ILinkedListNode<E> nextNode);

  /**
   * Swaps the element of the current {@link ILinkedListNode} with the element of
   * the next node of the current {@link ILinkedListNode}.
   * 
   * @throws ArgumentDoesNotHaveAttributeException if the current
   *                                               {@link ILinkedListNode} does
   *                                               not have a next node
   */
  void swapElementWithNextNode();
}
