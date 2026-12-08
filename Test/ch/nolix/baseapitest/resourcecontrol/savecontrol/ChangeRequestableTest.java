/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.resourcecontrol.savecontrol;

import static ch.nolix.base.validation.validator.Validator.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.resourcecontrol.resourcerequest.ChangeRequestable;

/**
 * @author Silvan Wyss
 */
final class ChangeRequestableTest {
  @Test
  void testCase_isChangeFree_whenHasChanges() {
    // setup
    final var testUnit = mock(ChangeRequestable.class);
    when(testUnit.isChangeFree()).thenCallRealMethod();
    when(testUnit.hasChanges()).thenReturn(true);

    // execute
    final var result = testUnit.isChangeFree();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_isChangeFree_whenIsChangeFree() {
    // setup
    final var testUnit = mock(ChangeRequestable.class);
    when(testUnit.isChangeFree()).thenCallRealMethod();
    when(testUnit.hasChanges()).thenReturn(false);

    // execute
    final var result = testUnit.isChangeFree();

    // verify
    assertThat(result).isTrue();
  }
}
