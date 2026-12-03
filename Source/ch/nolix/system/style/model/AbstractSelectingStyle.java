/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.style.model;

import ch.nolix.base.datastructure.extendediterableview.ExtendedIterableView;
import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.systemapi.style.model.ISelectingStyleWithSelectors;
import ch.nolix.systemapi.style.stylable.StylableElement;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractSelectingStyle
extends AbstractStyle<ISelectingStyleWithSelectors>
implements ISelectingStyleWithSelectors {
  protected static final String SELECTOR_ID_HEADER = "SelectorId";

  protected static final String SELECTOR_TYPE_HEADER = "SelectorType";

  protected static final String SELECTOR_ROLE_HEADER = "SelectorRole";

  protected static final String SELECTOR_TOKEN_HEADER = "SelectorToken";

  private final String memberSelectorId;

  private final String memberSelectorType;

  private final ImmutableList<String> memberSelectorRoles;

  private final ImmutableList<String> memberSelectorTokens;

  /**
   * Creates a new {@link AbstractSelectingStyle} with the given
   * optionalSelectorId, optionalSelectorType, selectorRoles, selectorTokens,
   * attachingAttributes and subStyles.
   * 
   * @param optionalSelectorId
   * @param optionalSelectorType
   * @param selectorRoles
   * @param selectorTokens
   * @param attachingAttributes
   * @param subStyles
   */
  protected AbstractSelectingStyle(
    final String optionalSelectorId,
    final String optionalSelectorType,
    ExtendedIterable<String> selectorRoles,
    ExtendedIterable<String> selectorTokens,
    final ExtendedIterable<String> attachingAttributes,
    final ExtendedIterable<? extends ISelectingStyleWithSelectors> subStyles) {
    super(attachingAttributes, subStyles);

    Validator.assertThatTheStrings(selectorRoles).areNotBlank();
    Validator.assertThatTheStrings(selectorTokens).areNotBlank();

    memberSelectorId = optionalSelectorId;
    memberSelectorType = optionalSelectorType;
    memberSelectorRoles = ImmutableList.fromIterable(selectorRoles);
    memberSelectorTokens = ImmutableList.fromIterable(selectorTokens);
  }

  /**
   * @param selectorRole
   * @return true if the current {@link AbstractSelectingStyle} contains the given
   *         selectorRole, false otherwise
   */
  public final boolean containsSelectorRole(final String selectorRole) {
    return memberSelectorRoles.containsEqual(selectorRole);
  }

  /**
   * @return true if the current {@link AbstractSelectingStyle} contains selector
   *         roles, false otherwise
   */
  public final boolean containsSelectorRoles() {
    return memberSelectorRoles.containsAny();
  }

  /**
   * @param selectorToken
   * @return true if the current {@link AbstractSelectingStyle} contains the given
   *         selectorToken, false otherwise
   */
  public final boolean containsSelectorToken(final String selectorToken) {
    return memberSelectorTokens.containsEqual(selectorToken);
  }

  /**
   * @return true if the current {@link AbstractSelectingStyle} contains selector
   *         tokens, false otherwise
   */
  public final boolean containsSelectorTokens() {
    return memberSelectorTokens.containsAny();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<Node<?>> getAttributes() {
    final ILinkedList<Node<?>> attributes = LinkedList.createEmpty();

    if (hasSelectorId()) {
      attributes.addAtEnd(ImmutableNode.withHeaderAndChildNode(SELECTOR_ID_HEADER, getSelectorId()));
    }

    if (hasSelectorType()) {
      attributes.addAtEnd(ImmutableNode.withHeaderAndChildNode(SELECTOR_TYPE_HEADER, getSelectorType()));
    }

    for (final var r : getSelectorRoles()) {
      attributes.addAtEnd(ImmutableNode.withHeaderAndChildNode(SELECTOR_ROLE_HEADER, r));
    }

    for (final var a : getAttachingAttributes()) {
      attributes.addAtEnd(
        ImmutableNode.withHeaderAndChildNode(ATTACHING_ATTRIBUTE_HEADER, ImmutableNode.fromString(a)));
    }

    for (final var s : getSubStyles()) {
      attributes.addAtEnd(s.getSpecification());
    }

    return attributes;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getSelectorId() {
    assertHasSelectorId();

    return memberSelectorId;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<String> getSelectorRoles() {
    return memberSelectorRoles;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<String> getSelectorTokens() {
    return memberSelectorTokens;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getSelectorType() {
    assertHasSelectorType();

    return memberSelectorType;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasSelectorId() {
    return memberSelectorId != null;
  }

  /**
   * @param selectorId
   * @return true if the current {@link AbstractSelectingStyle} has the given
   *         selectorId, false otherwise
   */
  public final boolean hasSelectorId(final String selectorId) {
    if (!hasSelectorId()) {
      return false;
    }

    return getSelectorId().equals(selectorId);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean hasSelectorType() {
    return memberSelectorType != null;
  }

  /**
   * @param selectorType
   * @return true if the current {@link AbstractSelectingStyle} has the given
   *         selectorType, false otherwise
   */
  public final boolean hasSelectorType(final Class<?> selectorType) {
    return //
    selectorType != null
    && hasSelectorType(selectorType.getSimpleName());
  }

  /**
   * @param selectorType
   * @return true if the current {@link AbstractSelectingStyle} has the given
   *         selectorType, false otherwise
   */
  public final boolean hasSelectorType(final String selectorType) {
    if (!hasSelectorType()) {
      return false;
    }

    return getSelectorType().equals(selectorType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean selectsElement(final StylableElement<?> element) {
    return selectorIdAllowsToSelectElement(element)
    && selectorTypeAllowsToSelectElement(element)
    && selectorRolesAllowToSelectElement(element)
    && selectorTokensAllowToSelectElement(element);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ISelectingStyleWithSelectors withAdditionalSelectorRole(final Enum<?> additionalSelectorRole) {
    final var additionalSelectorRoles = ImmutableList.withElement(additionalSelectorRole.toString());

    return withAdditionalSelectorRoles(additionalSelectorRoles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withAdditionalSelectorRole(final String additionalSelectorRole) {
    final var additionalSelectorRoles = ImmutableList.withElement(additionalSelectorRole);

    return withAdditionalSelectorRoles(additionalSelectorRoles);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withAdditionalSelectorRoles(final Enum<?>... additionalSelectorRoles) {
    final var additionalSelectorRolesStrings = //
    ExtendedIterableView.forArray(additionalSelectorRoles).getViewOf(Object::toString);

    return withAdditionalSelectorRoles(additionalSelectorRolesStrings);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withAdditionalSelectorRoles(final String... additionalSelectorRoles) {
    final var selectorRolesContainer = ExtendedIterableView.forArray(additionalSelectorRoles);

    return withAdditionalSelectorRoles(selectorRolesContainer);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withAdditionalSelectorToken(final String additionalSelectorToken) {
    final var additionalSelectorTokens = ImmutableList.withElement(additionalSelectorToken);

    return withAdditionalSelectorTokens(additionalSelectorTokens);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withAdditionalSelectorTokens(final String... additionalSelectorTokens) {
    final var additionalSelectorTokensContainer = ExtendedIterableView.forArray(additionalSelectorTokens);

    return withAdditionalSelectorTokens(additionalSelectorTokensContainer);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ISelectingStyleWithSelectors withSelectorType(final Class<?> selectorType) {
    return withSelectorType(selectorType.getSimpleName());
  }

  /**
   * @throws RuntimeException if the current {@link AbstractSelectingStyle} does
   *                          not have a selector id
   */
  private void assertHasSelectorId() {
    if (!hasSelectorId()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "selector id");
    }
  }

  /**
   * @throws RuntimeException if the current {@link AbstractSelectingStyle} does
   *                          not have a selector type
   */
  private void assertHasSelectorType() {
    if (!hasSelectorType()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "selector type");
    }
  }

  /**
   * @param element
   * @return true if the selector id of the current
   *         {@link AbstractSelectingStyle} allows to select the given element,
   *         false otherwise
   */
  private boolean selectorIdAllowsToSelectElement(final StylableElement<?> element) {
    return !hasSelectorId() || element.hasId(getSelectorId());
  }

  /**
   * @param element
   * @return true if the selector roles of the current
   *         {@link AbstractSelectingStyle} allow to select the given element,
   *         false otherwise
   */
  private boolean selectorRolesAllowToSelectElement(final StylableElement<?> element) {
    return !containsSelectorRoles() || getSelectorRoles().containsMatching(element::hasRole);
  }

  /**
   * @param element
   * @return true if the selector tokens of the current
   *         {@link AbstractSelectingStyle} allow to select the given element,
   *         false otherwise
   */
  private boolean selectorTokensAllowToSelectElement(final StylableElement<?> element) {
    return !containsSelectorTokens() || getSelectorTokens().containsAny(element.getTokens());
  }

  /**
   * @param element
   * @return true if the selector type of the current
   *         {@link AbstractSelectingStyle} allows to select the given element,
   *         false otherwise
   */
  private boolean selectorTypeAllowsToSelectElement(final StylableElement<?> element) {
    return !hasSelectorType() || element.isOfType(getSelectorType());
  }
}
