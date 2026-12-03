/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.controltool;

import ch.nolix.baseapi.datastructure.list.IArrayList;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class ControlToolHelper {
  /**
   * Prevents that an instance of the {@link ControlToolHelper} can be created.
   */
  private ControlToolHelper() {
  }

  /**
   * Fills up the child controls of the given control into the given list
   * recursively.
   * 
   * @param control
   * @param list
   */
  public static void fillUpChildControlsOfControlIntoListRecursively(
    final Control<?, ?> control,
    final IArrayList<Control<?, ?>> list) {
    final var childControls = control.getStoredChildControls();

    for (final var c : childControls) {
      list.addAtEnd(c);
      fillUpChildControlsOfControlIntoListRecursively(c, list);
    }
  }

  /**
   * Fills up the structure controls of the given control into the given list
   * recursively.
   * 
   * @param control
   * @param list
   */
  public static void fillUpStructureControlsOfControlIntoListRecursively(
    final Control<?, ?> control,
    final IArrayList<Control<?, ?>> list) {
    final var structureControls = control.getStoredStructureControls();

    for (final var s : structureControls) {
      list.addAtEnd(s);
      fillUpStructureControlsOfControlIntoListRecursively(s, list);
    }
  }
}
