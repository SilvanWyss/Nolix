/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.testing.performancetest;

import java.util.function.IntFunction;

import ch.nolix.base.validation.performance.ObjectSupplierMediator;
import ch.nolix.baseapi.validation.performance.IObjectSupplierMediator;

/**
 * @author Silvan Wyss
 */
public abstract class PerformanceTest { // NOSONAR: PerformanceTest does not have abstract methods.

  /**
   * @param objectSupplier
   * @param <O>            the type of the objects the given objectSupplier
   *                       supplies
   * @return a new {@link IObjectSupplierMediator} for the given objectSupplier
   */
  protected static final <O> IObjectSupplierMediator<O> expectOnAnObjectFrom(final IntFunction<O> objectSupplier) {
    return ObjectSupplierMediator.forObjectSupplier(objectSupplier);
  }
}
