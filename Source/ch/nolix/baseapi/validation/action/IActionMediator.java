/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.action;

/**
 * @author Silvan Wyss
 */
public interface IActionMediator {
  /**
   * Generates an error if the closure of the current {@link IActionMediator}
   * throws an exception.
   */
  void doesNotThrowException();

  /**
   * Generates an error if the closure of the current {@link IActionMediator}
   * does not throw an exception.
   * 
   * @return a new {@link IErrorWithOfTypeMethodMediator}
   */
  IErrorWithOfTypeMethodMediator throwsException();
}
