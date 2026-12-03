/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

/**
 * @author Silvan Wyss
 * @param <T> the type a {@link ITypeMediator} is for.
 */
public interface ITypeMediator<T> extends IObjectMediator<Class<T>> {
  /**
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not abstract
   */
  void isAbstract();

  /**
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not a class
   */
  void isClass();

  /**
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not concrete
   */
  void isConcrete();

  /**
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not an enum
   */
  void isEnum();

  /**
   * @param paramInterface
   * @throws RuntimeException if the given paramInterface is null or not an
   *                          interface
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not a class
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          does not implement the given paramInterface
   */
  void isImplementing(Class<?> paramInterface);

  /**
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is null or not an interface
   */
  void isInterface();

  /**
   * @param type
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is not a sub type of the given type
   */
  void isSubTypeOf(Class<?> type);

  /**
   * @param type
   * @throws RuntimeException if the argument of the current {@link ITypeMediator}
   *                          is not a super type of the given type
   */
  void isSuperTypeOf(Class<?> type);
}
