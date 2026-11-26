/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.testing.standardtest;

/**
 * @author Silvan Wyss
 */
public interface IExtendedThrownExceptionMediator extends IThrownExceptionMediator {
  /**
   * Generates an error if the exception of the current
   * {@link IExtendedThrownExceptionMediator} is not of the given type.
   * 
   * @param type
   * @param <E>  is the given {@link Exception} type
   * @return a new {@link IThrownExceptionMediator} that belongs to the test of
   *         the current {@link IExtendedThrownExceptionMediator} and is for the
   *         exception of the current {@link IExtendedThrownExceptionMediator}
   * @throws RuntimeException if the given type is null
   */
  <E extends Exception> IThrownExceptionMediator ofType(Class<E> type);
}
