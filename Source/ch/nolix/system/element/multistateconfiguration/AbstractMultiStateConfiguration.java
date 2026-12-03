/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.element.multistateconfiguration;

import java.lang.reflect.Field;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.errorcontrol.generalexception.WrapperException;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.system.element.base.AbstractElement;
import ch.nolix.systemapi.element.multistateconfiguration.MultiStateConfiguration;

/**
 * @author Silvan Wyss
 * @param <C> the type of a {@link AbstractMultiStateConfiguration}.
 * @param <S> the type of the {@link Enum} representation of the {@link State}s
 *            of a {@link AbstractMultiStateConfiguration}.
 */
public abstract class AbstractMultiStateConfiguration<C extends MultiStateConfiguration<C, S>, S extends Enum<S>>
extends AbstractElement
implements MultiStateConfiguration<C, S> {
  private final State<S> baseState;

  private final ExtendedIterable<State<S>> availableStates;

  private ExtendedIterable<AbstractProperty<S>> abstractProperties;

  /**
   * Creates a new {@link AbstractMultiStateConfiguration} with the given
   * baseState.
   * 
   * @param baseState
   */
  protected AbstractMultiStateConfiguration(final S baseState) {
    Validator.assertThat(baseState).thatIsNamed("base state").isNotNull();

    availableStates = new StateExtractor<S>().createStatesFromState(baseState);
    this.baseState = availableStates.getStoredFirst(s -> s.hasEnumValue(baseState));
  }

  /**
   * @param field
   * @return true if the given field stores an {@link AbstractProperty}, false
   *         otherwise
   */
  private static boolean fieldStoresProperty(final Field field) {
    return AbstractProperty.class.isAssignableFrom(field.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void addChild(final MultiStateConfiguration<?, S> child) {
    Validator.assertThat(child).thatIsNamed(LowerCaseVariableNameCatalog.CHILD).isNotNull();

    ((AbstractMultiStateConfiguration<?, S>) child).setParent(this);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean addedOrChangedAttribute(final Node<?> attribute) {
    for (final var p : getStoredProperties()) {
      if (attribute.getHeader().endsWith(p.getName())) {
        p.setValueFromSpecification(attribute);
        return true;
      }
    }

    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void addOrChangeAttribute(final Node<?> attribute) {
    if (!addedOrChangedAttribute(attribute)) {
      throw InvalidArgumentException.forArgumentAndArgumentName(attribute, LowerCaseVariableNameCatalog.ATTRIBUTE);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void addOrChangeAttribute(final String attribute) {
    final var attributeNode = ImmutableNode.fromString(attribute);

    addOrChangeAttribute(attributeNode);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<Node<?>> getAttributes() {
    final ILinkedList<Node<?>> attributes = LinkedList.createEmpty();

    for (final var p : getStoredProperties()) {
      p.fillUpValuesSpecificationInto(attributes);
    }

    return attributes;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S getBaseState() {
    return baseState.getEnumValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <T extends MultiStateConfiguration<T, S>> void removeChild(final T multiStateConfiguration) {
    @SuppressWarnings("unchecked")
    final var abstractMultiStateConfiguration = (AbstractMultiStateConfiguration<C, S>) multiStateConfiguration;

    abstractMultiStateConfiguration.removeParent();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final void reset() {
    getStoredProperties().forEach(AbstractProperty::setUndefined);
  }

  /**
   * Sets the values of the given element to the current
   * {@link AbstractMultiStateConfiguration}.
   * 
   * @param element
   */
  public final void setFrom(final C element) {
    @SuppressWarnings("unchecked")
    final var iterator = ((AbstractMultiStateConfiguration<C, S>) element).getStoredProperties().iterator();

    for (final var p : getStoredProperties()) {
      p.setFrom(iterator.next());
    }
  }

  /**
   * @return the current {@link AbstractMultiStateConfiguration} as concrete
   *         {@link AbstractMultiStateConfiguration}
   */
  @SuppressWarnings("unchecked")
  protected final C asConcrete() {
    return (C) this;
  }

  /**
   * Initializes the current {@link AbstractMultiStateConfiguration}.
   */
  protected final void initialize() {
    extractPropertiesIfNotExtracted();
  }

  /**
   * @return the available states of the current
   *         {@link AbstractMultiStateConfiguration}
   */
  final ExtendedIterable<State<S>> getAvailableStates() {
    return availableStates;
  }

  /**
   * @return the {@link State} object of the base state of the current
   *         {@link AbstractMultiStateConfiguration}
   */
  final State<S> getBaseStateObject() {
    return baseState;
  }

  /**
   * @return the properties of the current
   *         {@link AbstractMultiStateConfiguration}
   */
  final ExtendedIterable<AbstractProperty<S>> getStoredProperties() {
    extractPropertiesIfNotExtracted();

    return abstractProperties;
  }

  /**
   * @param state
   * @return the {@link State} object of the current
   *         {@link AbstractMultiStateConfiguration} for the given state
   * @throws RuntimeException if the current
   *                          {@link AbstractMultiStateConfiguration} does not
   *                          have the given state
   */
  final State<S> getStateObjectFor(final S state) {
    for (final var s : availableStates) {
      if (s.hasEnumValue(state)) {
        return s;
      }
    }

    throw InvalidArgumentException.forArgument(state);
  }

  /**
   * Extracts the properties of the current
   * {@link AbstractMultiStateConfiguration} if they are not extracted yet.
   */
  private void extractPropertiesIfNotExtracted() {
    if (!propertiesAreExtracted()) {
      extractPropertiesWhenNotExtracted();
    }
  }

  /**
   * Extracts the properties of the current
   * {@link AbstractMultiStateConfiguration} for the case that they are not
   * extracted yet.
   */
  private void extractPropertiesWhenNotExtracted() {
    final ILinkedList<AbstractProperty<S>> properties = LinkedList.createEmpty();
    fillUpPropertiesIntoList(properties);

    abstractProperties = properties;

    setItselsAsParentToProperties();
  }

  /**
   * Adds the property of the given field to the given list if the given field
   * stores a property.
   * 
   * @param field
   * @param list
   */
  private void fillUpPotentialPropertyFromFieldIntoList(
    final Field field,
    final ILinkedList<AbstractProperty<S>> list) {
    if (fieldStoresProperty(field)) {
      list.addAtEnd(getPropertyFromField(field));
    }
  }

  /**
   * Adds the properties of the current {@link AbstractMultiStateConfiguration}
   * that are declared in the given paramClass to the given list.
   * 
   * @param paramClass
   * @param list
   */
  private void fillUpPropertiesFromClassIntoList(
    final Class<?> paramClass,
    final ILinkedList<AbstractProperty<S>> list) {
    for (final var f : paramClass.getDeclaredFields()) {
      fillUpPotentialPropertyFromFieldIntoList(f, list);
    }
  }

  /**
   * Adds the properties of the current {@link AbstractMultiStateConfiguration}
   * to the given list.
   * 
   * @param list
   */
  private void fillUpPropertiesIntoList(final ILinkedList<AbstractProperty<S>> list) {
    Class<?> lClass = getClass();
    while (lClass != null) {
      fillUpPropertiesFromClassIntoList(lClass, list);
      lClass = lClass.getSuperclass();
    }
  }

  /**
   * @param field
   * @return the property the given field stores in the current
   *         {@link AbstractMultiStateConfiguration}
   * @throws RuntimeException if the given field cannot be accessed
   */
  private AbstractProperty<S> getPropertyFromField(final Field field) {
    try {
      field.setAccessible(true);

      @SuppressWarnings("unchecked")
      final var property = (AbstractProperty<S>) (field.get(this));

      Validator.assertThat(property).isOfType(AbstractProperty.class);

      return property;
    } catch (final IllegalAccessException illegalAccessException) {
      throw WrapperException.forError(illegalAccessException);
    }
  }

  /**
   * @return the cascading properties of the current
   *         {@link AbstractMultiStateConfiguration}
   */
  @SuppressWarnings("unchecked")
  private ExtendedIterable<CascadingProperty<S, ?>> getStoredCascadingProperties() {
    return getStoredProperties().getStoredOfType(CascadingProperty.class);
  }

  /**
   * @return true if the properties of the current
   *         {@link AbstractMultiStateConfiguration} are extracted, false
   *         otherwise
   */
  private boolean propertiesAreExtracted() {
    return abstractProperties != null;
  }

  /**
   * Removes the parent of the current {@link AbstractMultiStateConfiguration}.
   */
  private void removeParent() {
    getStoredCascadingProperties().forEach(CascadingProperty::removeParentProperty);
  }

  /**
   * Sets the current {@link AbstractMultiStateConfiguration} as parent to its
   * properties.
   */
  private void setItselsAsParentToProperties() {
    for (final var p : getStoredProperties()) {
      p.setParent(this);
    }
  }

  /**
   * Sets the given parentElement as parent to the current
   * {@link AbstractMultiStateConfiguration}.
   * 
   * @param parentElement
   * @throws RuntimeException if the cascading properties of the current
   *                          {@link AbstractMultiStateConfiguration} do not
   *                          match the cascading properties of the given
   *                          parentElement
   */
  private void setParent(final AbstractMultiStateConfiguration<?, S> parentElement) {
    final var parentCascadingProperties = LinkedList.fromIterable(parentElement.getStoredCascadingProperties());

    for (final var p : getStoredCascadingProperties()) {
      p.setParentProperty(parentCascadingProperties.removeAndGetStoredFirst(pp -> pp.hasSameNameAs(p)));
    }

    Validator.assertThat(parentCascadingProperties).thatIsNamed("remaining parent cascading properties").isEmpty();
  }
}
