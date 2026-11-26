/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.linkedlist;

import java.util.function.Predicate;

import ch.nolix.baseapi.datastructure.linkedlist.ILinkedListNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * A {@link LinkedListNode} contains an element and can have a next node.
 * 
 * @author Silvan Wyss
 * @param <E> the type of the element of a {@link LinkedListNode}.
 */
public final class LinkedListNode<E> implements ILinkedListNode<E> {
  private E memberElement;

  private ILinkedListNode<E> nullableNextNode;

  /**
   * Creates a new {@link LinkedListNode} with the given element.
   * 
   * @param element
   * @throws RuntimeException if the given element is null
   */
  private LinkedListNode(final E element) {
    setElement(element);
  }

  /**
   * @param element
   * @param <T>     the type of the given element
   * @return a new {@link LinkedListNode} with the given element
   * @throws RuntimeException if the given element is null
   */
  public static <T> LinkedListNode<T> withElement(final T element) {
    return new LinkedListNode<>(element);
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public boolean contains(final Predicate<E> selector) {
    return selector.test(memberElement);
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public boolean contains(final Object element) {
    return memberElement == element;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public E getElement() {
    return memberElement;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public ILinkedListNode<E> getNextNode() {
    if (nullableNextNode == null) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "next node");
    }

    return nullableNextNode;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasNextNode() {
    return nullableNextNode != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeNextNode() {
    nullableNextNode = null;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public void setElement(final E element) {
    if (element == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.ELEMENT);
    }

    memberElement = element;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public void setNextNode(final ILinkedListNode<E> nextNode) {
    if (nextNode == null) {
      throw ArgumentIsNullException.forArgumentName("next node");
    }

    nullableNextNode = nextNode;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public void swapElementWithNextNode() {
    if (nullableNextNode == null) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "next node");
    }

    final var element = nullableNextNode.getElement();
    nullableNextNode.setElement(memberElement);
    setElement(element);
  }
}
