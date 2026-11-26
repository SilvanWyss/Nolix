/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.webgui.main;

import ch.nolix.baseapi.document.node.Node;

/**
 * @author Silvan Wyss
 */
public interface IControlFactoryUnit {
  /**
   * @param type
   * @return true if the current {@link IControlFactoryUnit} can create a control
   *         of the given type, false otherwise
   */
  boolean canCreateControlOfType(String type);

  /**
   * @param specification
   * @return a new control from the given specification
   * @throws RuntimeException if the current {@link IControlFactoryUnit} cannot
   *                          create a control from the given specification
   */
  Control<?, ?> createControlFromSpecification(Node<?> specification);

  /**
   * @param type
   * @return a new control of the given type
   * @throws RuntimeException if the current {@link IControlFactoryUnit} cannot
   *                          create a control of the given type
   */
  Control<?, ?> createControlOfType(String type);

  /**
   * Registers the given controlClass at the current {@link IControlFactoryUnit}.
   * 
   * @param controlClass
   */
  void registerControlClass(
    Class<? extends Control<?, ?>> controlClass);

  /**
   * Registers the given controlClasses at the current
   * {@link IControlFactoryUnit}.
   * 
   * @param controlClasses
   */
  @SuppressWarnings("unchecked")
  void registerControlClasses(Class<? extends Control<?, ?>>... controlClasses);
}
