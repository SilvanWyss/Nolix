/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.modelflyweight.entityflyweight;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import ch.nolix.system.objectdata.modelflyweight.EntityFlyWeight;

/**
 * @author Silvan Wyss
 */
final class EntityFlyWeightTest {
  @Test
  void testCase_noteInsertIntoDatabase() {
    // setup
    final var insertAction = Mockito.mock(Runnable.class);
    final var testUnit = EntityFlyWeight.withInsertAction(insertAction);

    // execute
    testUnit.noteInsertIntoDatabase();

    // verify
    Mockito.verify(insertAction).run();
  }
}
