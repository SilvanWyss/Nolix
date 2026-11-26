/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.license;

/**
 * @author Silvan Wyss
 */
public interface IConditionMediator {
  /**
   * Requires the feature of the given type if the condition of the current
   * {@link IConditionMediator} is fulfilled.
   * 
   * @param type
   * @param <F>  the type of the feature
   * @return a new {@link IAdditionalConditionMediator}
   * @throws RuntimeException if the condition of the current
   *                          {@link IConditionMediator} is fulfilled and the
   *                          feature of the given type is not licensed
   */
  <F extends Feature> IAdditionalConditionMediator thenRequireFeature(Class<F> type);
}
