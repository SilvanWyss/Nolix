/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.validator;

import java.util.function.IntFunction;

import ch.nolix.base.validation.performance.ObjectSupplierMediator;
import ch.nolix.baseapi.validation.performance.IObjectSupplierMediator;

/**
 * The {@link PerformanceValidator} provides methods to validate the performance
 * of actions.
 * 
 * Of the {@link PerformanceValidator} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class PerformanceValidator {
  /**
   * Prevents that an instance of the {@link PerformanceValidator} can be created.
   */
  private PerformanceValidator() {
  }

  /**
   * @param objectSupplier
   * @param <O>            the type of the objects the given objectSupplier
   *                       supplies
   * @return a new {@link IObjectSupplierMediator} for the given objectSupplier
   */
  public static <O> IObjectSupplierMediator<O> assertThatOnAnObjectFrom(final IntFunction<O> objectSupplier) {
    return ObjectSupplierMediator.forObjectSupplier(objectSupplier);
  }
}
