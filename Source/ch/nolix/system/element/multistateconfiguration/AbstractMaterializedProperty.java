/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.element.multistateconfiguration;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

import ch.nolix.base.commontype.stringexaminer.StringExaminer;
import ch.nolix.base.document.node.ImmutableNode;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.systemapi.element.multistateconfiguration.ValueStoringState;

/**
 * @author Silvan Wyss
 * @param <S> the type of the state of the
 *            {@link AbstractMultiStateConfiguration} of a
 *            {@link AbstractMaterializedProperty}.
 * @param <V> the type of the values of a {@link AbstractMaterializedProperty}.
 */
public abstract class AbstractMaterializedProperty<S extends Enum<S>, V> extends AbstractProperty<S> {
  private static final String NONE_HEADER = "None";

  private static final StringExaminer STRING_EXAMINER = new StringExaminer();

  private final Function<Node<?>, V> valueCreator;

  private final Function<V, Node<?>> specificationCreator;

  private final BiConsumer<S, V> setterMethod;

  protected final StateProperty<V>[] stateProperties;

  /**
   * Creates a new {@link AbstractMaterializedProperty} with the given name,
   * stateClass, valueCreator and specificationCreator.
   * 
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   */
  @SuppressWarnings("unchecked")
  protected AbstractMaterializedProperty(
    final String name,
    final Class<S> stateClass,
    final Function<Node<?>, V> valueCreator,
    final Function<V, Node<?>> specificationCreator) {
    super(name);

    Validator.assertThat(valueCreator).thatIsNamed("value creator").isNotNull();
    Validator.assertThat(specificationCreator).thatIsNamed("specification creator").isNotNull();

    stateProperties = new StateProperty[stateClass.getEnumConstants().length];
    this.valueCreator = valueCreator;
    this.specificationCreator = specificationCreator;
    setterMethod = null;

    extractStateProperties();
  }

  /**
   * Creates a new {@link AbstractMaterializedProperty} with the given name,
   * stateClass, valueCreator, specificationCreator and setterMethod.
   * 
   * @param name
   * @param stateClass
   * @param valueCreator
   * @param specificationCreator
   * @param setterMethod
   */
  @SuppressWarnings("unchecked")
  protected AbstractMaterializedProperty(
    final String name,
    final Class<S> stateClass,
    final Function<Node<?>, V> valueCreator,
    final Function<V, Node<?>> specificationCreator,
    final BiConsumer<S, V> setterMethod) {
    super(name);

    Validator.assertThat(valueCreator).thatIsNamed("value creator").isNotNull();
    Validator.assertThat(specificationCreator).thatIsNamed("specification creator").isNotNull();
    Validator.assertThat(setterMethod).thatIsNamed("setter method").isNotNull();

    stateProperties = new StateProperty[stateClass.getEnumConstants().length];
    this.valueCreator = valueCreator;
    this.specificationCreator = specificationCreator;
    this.setterMethod = setterMethod;

    extractStateProperties();
  }

  /**
   * @param state
   * @return the {@link ValueStoringState} of the current
   *         {@link AbstractMaterializedProperty} for the given state
   */
  public final ValueStoringState getAssignmentTypeForState(final S state) {
    return stateProperties[(getStateOf(state).getIndex())].getAssignmentType();
  }

  /**
   * @param state
   * @return a {@link Optional} with the value of the current
   *         {@link AbstractMaterializedProperty} for the given state if the
   *         current {@link AbstractMaterializedProperty} has a value for the
   *         given state, an empty {@link Optional} otherwise
   */
  public final Optional<V> getOptionalValueOfState(final S state) {
    final var stateProperty = stateProperties[getStateOf(state).getIndex()];

    if (!stateProperty.hasValue()) {
      return Optional.empty();
    }

    return Optional.of(stateProperty.getValue());
  }

  /**
   * @param state
   * @return the value of the current {@link AbstractMaterializedProperty} for the
   *         given state
   * @throws RuntimeException if the current {@link AbstractMaterializedProperty}
   *                          does not have a value for the given state
   */
  public final V getValueOfState(final S state) {
    return stateProperties[getStateOf(state).getIndex()].getValue();
  }

  /**
   * @param state
   * @return the value of the current {@link AbstractMaterializedProperty} when
   *         its parent element has the given state
   */
  public final V getValueWhenHasState(final S state) {
    return getValueWhenHasState(getStateOf(state));
  }

  /**
   * @return true if the current {@link AbstractMaterializedProperty} has a setter
   *         method, false otherwise
   */
  public final boolean hasSetterMethod() {
    return setterMethod != null;
  }

  /**
   * @param state
   * @return true if the current {@link AbstractMaterializedProperty} has a value
   *         for the given state, false otherwise
   */
  public final boolean hasValueForState(final S state) {
    return stateProperties[getStateOf(state).getIndex()].hasValue();
  }

  /**
   * @param state
   * @return true if the current {@link AbstractMaterializedProperty} has a value
   *         or is defined as empty for the given state, false otherwise
   */
  public final boolean hasValueOrIsEmptyForState(final S state) {
    return stateProperties[getStateOf(state).getIndex()].hasValueOrDefinesEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setUndefined() {
    for (final var p : stateProperties) {
      p.setForwarding();
    }
  }

  /**
   * Sets the current {@link AbstractMaterializedProperty} undefined for the given
   * state.
   * 
   * @param state
   */
  public void setUndefinedForState(final S state) {
    stateProperties[getStateOf(state).getIndex()].setForwarding();
  }

  /**
   * Sets the given value for the given state to the current
   * {@link AbstractMaterializedProperty}.
   * 
   * @param state
   * @param value
   */
  public final void setValueForState(final S state, final V value) {
    stateProperties[getStateOf(state).getIndex()].setValue(value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void fillUpValuesSpecificationInto(final ILinkedList<Node<?>> list) {
    for (final var s : parent.getAvailableStates()) {
      final var stateProperty = stateProperties[s.getIndex()];
      final var assignmentType = stateProperty.getAssignmentType();

      switch (assignmentType) {
        case STORING_VALUE:

          final var valueSpecification = ImmutableNode.withHeaderAndChildNode(
            s.getQualifyingPrefix() + getName(),
            specificationCreator.apply(stateProperty.getValue()).getStoredSingleChildNode());

          list.addAtEnd(valueSpecification);

          break;
        case DEFINING_EMPTY:

          list.addAtEnd(ImmutableNode.withHeaderAndChildNode(s.getQualifyingPrefix() + getName(), NONE_HEADER));

          break;
        case FORWARDING:
          break;
        default:
          throw InvalidArgumentException.forArgument(assignmentType);
      }
    }
  }

  /**
   * @return the state property of the base state of the current
   *         {@link AbstractMaterializedProperty}
   */
  protected final StateProperty<V> getStoredBaseStateProperty() {
    return stateProperties[parent.getBaseStateObject().getIndex()];
  }

  /**
   * @param state
   * @return the {@link State} object of the given state
   */
  protected final State<S> getStateOf(final S state) {
    return parent.getStateObjectFor(state);
  }

  /**
   * @param state
   * @return the value of the current {@link AbstractMaterializedProperty} for
   *         the given state for the case that it has the given state
   */
  protected abstract V getValueWhenHasState(State<S> state);

  // mehod declaration
  /**
   * @param currentStateObject
   * @return true if the current {@link AbstractMaterializedProperty} has a
   *         value for the given currentStateObject for the case that it has the
   *         given currentStateObject, false otherwise
   */
  protected abstract boolean hasValueWhenHasState(State<S> currentStateObject);

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  protected void setFrom(final AbstractProperty<S> property) {
    setFrom((AbstractMaterializedProperty<S, V>) property);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void setValueFromSpecification(final Node<?> specification) {
    for (final var s : parent.getAvailableStates()) {
      if (STRING_EXAMINER.startsWithIgnoringCase(specification.getHeader(), s.getQualifyingPrefix())) {
        setValueFromSpecificationToState(s, specification);
        return;
      }
    }

    throw //
    InvalidArgumentException.forArgumentAndArgumentName(specification, LowerCaseVariableNameCatalog.SPECIFICATION);
  }

  /**
   * Creates an undefined state property for each state of the current
   * {@link AbstractMaterializedProperty}.
   */
  private void extractStateProperties() {
    for (var i = 0; i < stateProperties.length; i++) {
      stateProperties[i] = StateProperty.createUndefinedStateProperty();
    }
  }

  /**
   * Sets the values of the given materializedProperty to the current
   * {@link AbstractMaterializedProperty}.
   * 
   * @param materializedProperty
   */
  private void setFrom(final AbstractMaterializedProperty<S, V> materializedProperty) {
    for (var i = 0; i < stateProperties.length; i++) {
      final var assignemntType = materializedProperty.stateProperties[i].getAssignmentType();

      switch (assignemntType) {
        case STORING_VALUE:
          stateProperties[i].setValue(materializedProperty.stateProperties[i].getValue());
          break;
        case DEFINING_EMPTY:
          stateProperties[i].setEmpty();
          break;
        case FORWARDING:
          stateProperties[i].setForwarding();
          break;
        default:
          throw InvalidArgumentException.forArgument(assignemntType);
      }
    }
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * Sets the given value for the given state to the current
   * {@link AbstractMaterializedProperty} using its setter method if it has one.
   * 
   * @param state
   * @param value
   */
  private void setValueForStateUsingSetterMethod(final S state, final V value) {
    if (setterMethod == null) {
      setValueForState(state, value);
    } else {
      setterMethod.accept(state, value);
    }
  }

  /**
   * Sets the value from the given specification for the given state to the
   * current {@link AbstractMaterializedProperty}.
   * 
   * @param state
   * @param specification
   */
  private void setValueFromSpecificationToState(final State<S> state, final Node<?> specification) {
    if (specification.getSingleChildNodeHeader().equals(NONE_HEADER)) {
      stateProperties[state.getIndex()].setEmpty();
    } else {
      setValueForStateUsingSetterMethod(state.getEnumValue(), valueCreator.apply(specification));
    }
  }
}
