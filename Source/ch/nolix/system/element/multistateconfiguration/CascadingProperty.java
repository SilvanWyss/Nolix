/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.element.multistateconfiguration;

import java.util.function.BiConsumer;
import java.util.function.Function;

import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <S> the type of the states of a {@link CascadingProperty}.
 * @param <V> the type of the values of a {@link CascadingProperty}.
 */
public final class CascadingProperty<S extends Enum<S>, V> extends AbstractMaterializedProperty<S, V> {
  private final V defaultValue;

  private CascadingProperty<S, V> parentProperty;

  /**
   * Creates a new {@link CascadingProperty} with the given name, stateClass,
   * valueCreator, specificationCreator and defaultValue.
   * 
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   * @param defaultValue
   */
  private CascadingProperty(
    final String name,
    final Class<S> stateClass,
    final Function<Node<?>, V> valueCreator,
    final Function<V, Node<?>> specificationCreator,
    final V defaultValue) {
    super(name, stateClass, valueCreator, specificationCreator);

    Validator.assertThat(defaultValue).thatIsNamed(LowerCaseVariableNameCatalog.DEFAULT_VALUE).isNotNull();

    this.defaultValue = defaultValue;
  }

  /**
   * Creates a new {@link CascadingProperty} with the given name, stateClass,
   * valueCreator, specificationCreator, setterMethod and defaultValue.
   * 
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   * @param setterMethod
   * @param defaultValue
   */
  private CascadingProperty(
    final String name,
    final Class<S> stateClass,
    final Function<Node<?>, V> valueCreator,
    final Function<V, Node<?>> specificationCreator,
    final BiConsumer<S, V> setterMethod,
    final V defaultValue) {
    super(name, stateClass, valueCreator, specificationCreator, setterMethod);

    Validator.assertThat(defaultValue).thatIsNamed(LowerCaseVariableNameCatalog.DEFAULT_VALUE).isNotNull();

    this.defaultValue = defaultValue;
  }

  /**
   * @param name
   * @param stateClass
   * @param defaultValue
   * @param <S2>         the type of the states of the created
   *                     {@link CascadingProperty}
   * @return a new {@link CascadingProperty} for booleans with the given name,
   *         stateClass and defaultValue
   */
  public static <S2 extends Enum<S2>> CascadingProperty<S2, Boolean> forBooleanWithNameAndStateClassAndDefaultValue(
    final String name,
    final Class<S2> stateClass,
    final boolean defaultValue) {
    return //
    new CascadingProperty<>(
      name,
      stateClass,
      Node::getSingleChildNodeAsBoolean,
      ImmutableNode::withChildNode,
      defaultValue);
  }

  /**
   * @param name
   * @param stateClass
   * @param setterMethod
   * @param defaultValue
   * @param <S2>         the type of the states of the created
   *                     {@link CascadingProperty}
   * @return a new {@link CascadingProperty} for ints with the given name,
   *         stateClass, setterMethod and defaultValue
   */
  public static <S2 extends Enum<S2>> CascadingProperty<S2, Integer>//
  forIntWithNameAndStateClassAndSetterMethodAndDefaultValue(
    final String name,
    final Class<S2> stateClass,
    final BiConsumer<S2, Integer> setterMethod,
    final int defaultValue) {
    return //
    new CascadingProperty<>(
      name,
      stateClass,
      Node::getSingleChildNodeAsInt,
      ImmutableNode::withChildNode,
      setterMethod,
      defaultValue);
  }

  /**
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   * @param defaultValue
   * @param <S2>                 the type of the states of the created
   *                             {@link CascadingProperty}
   * @param <V2>                 the type of the values of the created
   *                             {@link CascadingProperty}
   * @return a new {@link CascadingProperty} with the given name, stateClass,
   *         valueCreator, specificationCreator and defaultValue
   */
  public static <S2 extends Enum<S2>, V2> CascadingProperty<S2, V2> //
  withNameAndStateClassAndValueMapperAndSpecificationMapperAndDefaultValue(
    final String name,
    final Class<S2> stateClass,
    final Function<Node<?>, V2> valueCreator,
    final Function<V2, Node<?>> specificationCreator,
    final V2 defaultValue) {
    return new CascadingProperty<>(name, stateClass, valueCreator, specificationCreator, defaultValue);
  }

  /**
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   * @param setterMethod
   * @param defaultValue
   * @param <S2>                 the type of the states of the created
   *                             {@link CascadingProperty}
   * @param <V2>                 the type of the values of the created
   *                             {@link CascadingProperty}
   * @return a new {@link CascadingProperty} with the given name, stateClass,
   *         valueCreator, specificationCreator, setterMethod and defaultValue
   */
  public static <S2 extends Enum<S2>, V2> CascadingProperty<S2, V2> //
  withNameAndStateClassAndValueMapperAndSpecificationMapperAndSetterAndDefaultValue(
    final String name,
    final Class<S2> stateClass,
    final Function<Node<?>, V2> valueCreator,
    final Function<V2, Node<?>> specificationCreator,
    final BiConsumer<S2, V2> setterMethod,
    final V2 defaultValue) {
    return new CascadingProperty<>(name, stateClass, valueCreator, specificationCreator, setterMethod, defaultValue);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected V getValueWhenHasState(final State<S> state) {
    final var stateProperty = stateProperties[state.getIndex()];
    if (stateProperty.hasValueOrDefinesEmpty()) {
      return stateProperty.getValue();
    }

    final var baseStateProperty = getStoredBaseStateProperty();
    if (baseStateProperty.hasValueOrDefinesEmpty()) {
      return baseStateProperty.getValue();
    }

    if (hasParentProperty()) {
      return parentProperty.getValueWhenHasState(state);
    }

    return defaultValue;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected boolean hasValueWhenHasState(final State<S> state) {
    final var stateProperty = stateProperties[state.getIndex()];
    if (stateProperty.hasValueOrDefinesEmpty()) {
      return stateProperty.hasValue();
    }

    final var baseStateProperty = getStoredBaseStateProperty();
    if (baseStateProperty.hasValueOrDefinesEmpty()) {
      return baseStateProperty.hasValue();
    }

    return hasParentProperty() && parentProperty.hasValueWhenHasState(state);
  }

  /**
   * Removes the parent property of the current {@link CascadingProperty}.
   */
  void removeParentProperty() {
    parentProperty = null;
  }

  /**
   * Sets the given parentProperty to the current {@link CascadingProperty}.
   * 
   * @param parentProperty
   * @throws RuntimeException if the given parentProperty is null
   */
  @SuppressWarnings("unchecked")
  void setParentProperty(final CascadingProperty<S, ?> parentProperty) {
    Validator.assertThat(parentProperty).thatIsNamed("parent property").isNotNull();

    this.parentProperty = (CascadingProperty<S, V>) parentProperty;
  }

  /**
   * @return true if the current {@link CascadingProperty} has a parent property,
   *         false otherwise
   */
  private boolean hasParentProperty() {
    return parentProperty != null;
  }
}
