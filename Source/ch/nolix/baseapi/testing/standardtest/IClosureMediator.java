/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.testing.standardtest;

/**
 * @author Silvan Wyss
 */
public interface IClosureMediator {
  /**
   * Generates an error if the closure of the current {@link IClosureMediator}
   * throws an exception.
   */
  void doesNotThrowException();

  /**
   * Generates an error if the closure of the current {@link IClosureMediator}
   * does not throw an exception.
   * 
   * @return a new {@link IExtendedThrownExceptionMediator}
   */
  IExtendedThrownExceptionMediator throwsException();
}
