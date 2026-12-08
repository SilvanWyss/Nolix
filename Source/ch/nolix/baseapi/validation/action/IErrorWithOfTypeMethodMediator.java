/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.action;

/**
 * @author Silvan Wyss
 */
public interface IErrorWithOfTypeMethodMediator extends IErrorMediator {
  /**
   * Generates an error if the exception of the current
   * {@link IErrorWithOfTypeMethodMediator} is not of the given type.
   * 
   * @param type
   * @param <E>  is the given {@link Exception} type
   * @return a new {@link IErrorMediator} that belongs to the test of
   *         the current {@link IErrorWithOfTypeMethodMediator} and is for the
   *         exception of the current {@link IErrorWithOfTypeMethodMediator}
   * @throws RuntimeException if the given type is null
   */
  <E extends Exception> IErrorMediator ofType(Class<E> type);
}
