/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.validation.object;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/**
 * @author Silvan Wyss
 */
public interface MethodMediator extends ObjectMediator<Method> {
  /**
   * @return the current {@link MethodMediator}
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} has annotations
   */
  MethodMediator doesNotHaveAnnotations();

  /**
   * @return the current {@link MethodMediator}
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} returns something
   */
  MethodMediator doesNotReturnAnything();

  /**
   * @param annotationType
   * @param <A>            the type of the annotation
   * @return the current {@link MethodMediator}
   * @throws RuntimeException if the given annotationType is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} does not have an annotation
   *                          of the given annotationType
   */
  <A extends Annotation> MethodMediator hasAnnotation(Class<A> annotationType);

  /**
   * @param type
   * @return the current {@link MethodMediator}
   * @throws RuntimeException if the given type is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} has a parameter that is not
   *                          of the given type
   */
  MethodMediator hasParametersOfTypeOnly(Class<String> type);

  /**
   * @param returnType
   * @return the current {@link MethodMediator}
   * @throws RuntimeException if the given returnType is null
   * @throws RuntimeException if the argument of the current
   *                          {@link MethodMediator} is null or does not have the
   *                          given returnType
   */
  MethodMediator hasReturnType(Class<?> returnType);
}
