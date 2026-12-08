/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.validator;

import ch.nolix.base.testing.standardtest.ClosureMediator;
import ch.nolix.baseapi.testing.standardtest.IClosureMediator;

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
   * @return a new {@link IClosureMediator} for the given action
   * @throws RuntimeException if the given action is null
   */
  public static IClosureMediator assertThatRunning(final Runnable action) {
    return ClosureMediator.forClosure(action);
  }
}
