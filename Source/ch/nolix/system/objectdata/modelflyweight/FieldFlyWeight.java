/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.modelflyweight;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.systemapi.objectdata.modelflyweight.IFieldFlyWeight;

/**
 * @author Silvan Wyss
 */
public final class FieldFlyWeight implements IFieldFlyWeight {
  private final Runnable updateAction;

  /**
   * Creates a new {@link FieldFlyWeight} with the given updateAction.
   * 
   * @param updateAction
   */
  private FieldFlyWeight(final Runnable updateAction) {
    Validator.assertThat(updateAction).thatIsNamed("update action").isNotNull();

    this.updateAction = updateAction;
  }

  /**
   * @param updateAction
   * @return a new {@link FieldFlyWeight} with the given updateAction
   */
  public static FieldFlyWeight withUpdateAction(final Runnable updateAction) {
    return new FieldFlyWeight(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isVoid() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void noteUpdate() {
    updateAction.run();
  }
}
