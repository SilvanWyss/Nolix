/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.node;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import ch.nolix.base.document.node.ImmutableNode;

/**
 * @author Silvan Wyss
 */
final class NodeTest extends BaseNodeTest<ImmutableNode> {
  /**
   * {@inheritDoc}
   */
  @Override
  protected ImmutableNode createBlankNode() {
    return ImmutableNode.EMPTY_NODE;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected ImmutableNode createNodeWithHeader(final String header) {
    return ImmutableNode.withHeader(header);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected ImmutableNode createNodeWithHeaderAndChildNodes(final String header, final String... childNodes) {
    return ImmutableNode.withHeaderAndChildNodes(header, childNodes);
  }

  @ParameterizedTest
  @CsvSource({
  "a, <a></a>",
  "a(b), <a>b</a>",
  "a(b(c)), <a><b>c</b></a>"
  })
  void testCase_toXml(final String nodeStringRepresentation, final String expectedXmlStringRepresentation) {
    // setup
    final var testUnit = ImmutableNode.fromString(nodeStringRepresentation);

    // execute
    final var result = testUnit.toXml();

    // verify
    assertThat(result).hasStringRepresentation(expectedXmlStringRepresentation);
  }

  @Test
  void testCase_withNewHeader_1A() {
    // setup
    final var testUnit = ImmutableNode.fromString("a(x,y)");

    // execute
    final var result = testUnit.withNewHeader("b");

    // verify
    assertThat(result).hasStringRepresentation("b(x,y)");
  }

  @Test
  void testCase_withNewHeader_1B() {
    // setup
    final var testUnit = ImmutableNode.fromString("(x,y)");

    // execute
    final var result = testUnit.withNewHeader("a");

    // verify
    assertThat(result).hasStringRepresentation("a(x,y)");
  }

  @Test
  void testCase_withNewHeader_1C() {
    // setup
    final var testUnit = ImmutableNode.fromString("a");

    // execute
    final var result = testUnit.withNewHeader("b");

    // verify
    assertThat(result).hasStringRepresentation("b");
  }
}
