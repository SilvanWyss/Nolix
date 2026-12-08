/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.validation.performance;

import java.util.function.Consumer;
import java.util.function.IntFunction;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.validation.performance.IActionMediator;
import ch.nolix.baseapi.validation.performance.IObjectSupplierMediator;

/**
 * @author Silvan Wyss
 * @param <O> the type of the {@link Object}s a {@link ObjectSupplierMediator}
 *            is for
 */
public final class ObjectSupplierMediator<O> implements IObjectSupplierMediator<O> {
  private final IntFunction<O> objectSupplier;

  /**
   * Creates a new {@link ObjectSupplierMediator} with the given objectSupplier.
   * 
   * @param objectSupplier
   */
  private ObjectSupplierMediator(final IntFunction<O> objectSupplier) {
    if (objectSupplier == null) {
      throw ArgumentIsNullException.forArgumentName("object supplier");
    }

    this.objectSupplier = objectSupplier;
  }

  /**
   * @param objectSupplier
   * @param <O2>           the type of the objects the given objectSupplier
   *                       supplies
   * @return a new {@link IObjectSupplierMediator} for the given objectSupplier
   */
  public static <O2> IObjectSupplierMediator<O2> forObjectSupplier(final IntFunction<O2> objectSupplier) {
    return new ObjectSupplierMediator<>(objectSupplier);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IActionMediator running(final Consumer<O> action) {
    return ActionMediator.forObjectSupplierAndAction(objectSupplier, action);
  }
}
