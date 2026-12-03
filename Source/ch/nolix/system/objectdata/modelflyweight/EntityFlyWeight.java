/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.modelflyweight;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.systemapi.objectdata.modelflyweight.IEntityFlyWeight;

/**
 * @author Silvan Wyss
 */
public final class EntityFlyWeight implements IEntityFlyWeight {
  private final Runnable insertAction;

  /**
   * Creates a new {@link EntityFlyWeight} with the given insertAction.
   * 
   * @param insertAction
   */
  private EntityFlyWeight(final Runnable insertAction) {
    Validator.assertThat(insertAction).thatIsNamed("insert action").isNotNull();

    this.insertAction = insertAction;
  }

  /**
   * @param insertAction
   * @return a new {@link EntityFlyWeight} with the given insertAction
   */
  public static EntityFlyWeight withInsertAction(final Runnable insertAction) {
    return new EntityFlyWeight(insertAction);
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
  public void noteInsertIntoDatabase() {
    insertAction.run();
  }
}
