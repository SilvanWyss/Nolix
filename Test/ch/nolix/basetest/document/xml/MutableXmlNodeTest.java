/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.document.xml;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.xml.MutableXmlNode;

/**
 * @author Silvan Wyss
 */
final class MutableXmlNodeTest {
  @Test
  void testCase_toString() {
    // setup
    final var testUnit = MutableXmlNode.createBlankMutableXmlNode().setName("Node");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("<Node></Node>");
  }

  @Test
  void testCase_toString_whenHas1Attribute() {
    // setup
    final var testUnit = MutableXmlNode.createBlankMutableXmlNode().setName("Node").addAttributeWithNameAndValue("key",
      "value");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("<Node key='value'></Node>");
  }

  @Test
  void testCase_toString_whenHas1ChildNode() {
    // setup
    final var testUnit = MutableXmlNode.createBlankMutableXmlNode().setName("Node")
      .addChildNode(MutableXmlNode.createBlankMutableXmlNode().setName("ChildNode"));

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("<Node><ChildNode></ChildNode></Node>");
  }

  @Test
  void testCase_toString_whenHas2Attributes() {
    // setup
    final var testUnit = MutableXmlNode.createBlankMutableXmlNode()
      .setName("Node")
      .addAttributeWithNameAndValue("key1", "value1")
      .addAttributeWithNameAndValue("key2", "value2");

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("<Node key1='value1' key2='value2'></Node>");
  }

  @Test
  void testCase_toString_whenHas2ChildNodes() {
    // setup
    final var testUnit = MutableXmlNode.createBlankMutableXmlNode()
      .setName("Node")
      .addChildNode(MutableXmlNode.createBlankMutableXmlNode().setName("ChildNode1"))
      .addChildNode(MutableXmlNode.createBlankMutableXmlNode().setName("ChildNode2"));

    // execute
    final var result = testUnit.toString();

    // verify
    assertThat(result).isEqualTo("<Node><ChildNode1></ChildNode1><ChildNode2></ChildNode2></Node>");
  }
}
