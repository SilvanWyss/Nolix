/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.main;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.systemapi.webgui.main.Control;
import ch.nolix.systemapi.webgui.main.IControlFactoryUnit;

/**
 * @author Silvan Wyss
 */
public final class ControlFactoryUnit implements IControlFactoryUnit {
  private final LinkedList<Class<? extends Control<?, ?>>> memberControlClasses = LinkedList.createEmpty();

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean canCreateControlOfType(final String type) {
    return containsControlClassWithName(type);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Control<?, ?> createControlFromSpecification(final Node<?> specification) {
    final var control = createControlOfType(specification.getHeader());

    control.resetFromSpecification(specification);

    return control;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Control<?, ?> createControlOfType(final String type) {
    final var controlClass = getControlClassByName(type);

    return ReflectionTool.createInstanceFromDefaultConstructorOfClass(controlClass);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void registerControlClass(
    final Class<? extends Control<?, ?>> controlClass) {
    assertDoesNotContainControlClassWithName(controlClass.getSimpleName());

    memberControlClasses.addAtEnd(controlClass);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  @SuppressWarnings("unchecked")
  public void registerControlClasses(final Class<? extends Control<?, ?>>... controlClasses) {
    for (final var c : controlClasses) {
      registerControlClass(c);
    }
  }

  /**
   * @param name
   * @throws RuntimeException if the current {@link ControlFactoryUnit} contains a
   *                          control class with the given name
   */
  private void assertDoesNotContainControlClassWithName(final String name) {
    if (containsControlClassWithName(name)) {
      throw InvalidArgumentException.forArgumentAndErrorPredicate(
        this,
        "contains already a Control class with the name '" + name + "'");
    }
  }

  /**
   * @param name
   * @return true if the current {@link ControlFactoryUnit} contains a control
   *         class with the given name, false otherwise
   */
  private boolean containsControlClassWithName(final String name) {
    return memberControlClasses.containsMatching(cc -> cc.getSimpleName().equals(name));
  }

  /**
   * @param name
   * @return the control class with the given name of the current
   *         {@link ControlFactoryUnit}
   */
  private Class<? extends Control<?, ?>> getControlClassByName(final String name) {
    return memberControlClasses.getStoredFirst(cc -> cc.getSimpleName().equals(name));
  }
}
