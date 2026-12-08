/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.programcontrol.function;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.foundation.util.FunctionService;

/**
 * @author Silvan Wyss
 */
final class FunctionCatalogTest {
  @Test
  void testCase_getFalse() {
    // execute
    final var result = FunctionService.getFalse();

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_getNull() {
    // execute
    final var result = FunctionService.getNull();

    // verify
    assertThat(result).isNull();
  }

  @Test
  void testCase_getOne() {
    // execute
    final var result = FunctionService.getOne();

    // verify
    assertThat(result).isEqualTo(1);
  }

  @Test
  void testCase_getStringRepresentationOf_whenAnIntIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf(2500);

    // verify
    assertThat(result).isEqualTo("2500");
  }

  @Test
  void testCase_getStringRepresentationOf_whenAStringIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf("Lorem ipsum");

    // verify
    assertThat(result).isEqualTo("Lorem ipsum");
  }

  @Test
  void testCase_getStringRepresentationOf_whenNullIsGiven() {
    // execute
    final var result = FunctionService.getStringRepresentationOf(null);

    // verify
    assertThat(result).isEqualTo("null");
  }

  @Test
  void testCase_getTrue() {
    // execute
    final var result = FunctionService.getTrue();

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_getTypeOf_whenIntIsGiven() {
    // execute
    final var result = FunctionService.getTypeOf(2500);

    // verify
    assertThat(result).is(Integer.class);
  }

  @Test
  void testCase_getTypeOf_whenStringIsGiven() {
    // execute
    final var result = FunctionService.getTypeOf("");

    // verify
    assertThat(result).is(String.class);
  }

  @Test
  void testCase_getZero() {
    // execute
    final var result = FunctionService.getZero();

    // verify
    assertThat(result).isEqualTo(0);
  }
}
