/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.chainednode.immutablechainednodecreation;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.nolix.base.document.chainednode.ImmutableChainedNode;

/**
 * @author Silvan Wyss
 */
final class ImmutableChainedNodeCreationTest {
  @ParameterizedTest
  @ValueSource(strings = {
  "",
  "a",
  "a.b",
  "a(b)",
  "a.b.c",
  "a(b,c)",
  "a(b(c))",
  "a.b.c.d",
  "a(b,c,d)",
  "a(b(c(d)))",
  "a.b.c.d.e.f.g.h",
  "a(b,c,d,e,f,g,h)",
  "a(b(c(d(e(f(g(h)))))))",
  "a(b).c(d).e(f).g(h)"
  })
  void testCase_fromString(final String string) {
    // execute
    final var result = ImmutableChainedNode.fromString(string);

    // verify
    assertThat(result).hasStringRepresentation(string);
  }
}
