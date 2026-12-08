/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.validator;

import ch.nolix.base.validation.action.ActionMediator;
import ch.nolix.baseapi.validation.action.IActionMediator;

/**
 * The {@link ActionValidator} provides methods to validate actions.
 * 
 * Of the {@link ActionValidator} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class ActionValidator {
  /**
   * Prevents that an instance of the {@link ActionValidator} can be created.
   */
  private ActionValidator() {
  }

  /**
   * @param action
   * @return a new {@link IActionMediator} for the given action
   * @throws RuntimeException if the given action is null
   */
  public static IActionMediator assertThatRunning(final Runnable action) {
    return ActionMediator.forClosure(action);
  }
}
