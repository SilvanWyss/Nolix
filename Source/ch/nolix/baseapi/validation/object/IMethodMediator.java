/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/**
 * @author Silvan Wyss
 */
public interface IMethodMediator extends IObjectMediator<Method> {
  /**
   * @return the current {@link IMethodMediator}
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} has annotations
   */
  IMethodMediator doesNotHaveAnnotations();

  /**
   * @return the current {@link IMethodMediator}
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} returns something
   */
  IMethodMediator doesNotReturnAnything();

  /**
   * @param annotationType
   * @param <A>            the type of the annotation
   * @return the current {@link IMethodMediator}
   * @throws RuntimeException if the given annotationType is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} does not have an annotation
   *                          of the given annotationType
   */
  <A extends Annotation> IMethodMediator hasAnnotation(Class<A> annotationType);

  /**
   * @param type
   * @return the current {@link IMethodMediator}
   * @throws RuntimeException if the given type is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} has a parameter that is not
   *                          of the given type
   */
  IMethodMediator hasParametersOfTypeOnly(Class<String> type);

  /**
   * @param returnType
   * @return the current {@link IMethodMediator}
   * @throws RuntimeException if the given returnType is null
   * @throws RuntimeException if the argument of the current
   *                          {@link IMethodMediator} is null or does not have the
   *                          given returnType
   */
  IMethodMediator hasReturnType(Class<?> returnType);
}
