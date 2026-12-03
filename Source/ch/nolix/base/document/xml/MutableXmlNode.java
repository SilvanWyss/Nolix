/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.xml;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.document.xml.IMutableXmlNode;
import ch.nolix.baseapi.document.xml.IXmlAttribute;
import ch.nolix.baseapi.document.xml.IXmlNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.generalcatalog.textcatalog.CharacterCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 */
public final class MutableXmlNode implements IMutableXmlNode {
  private String memberName;

  private String memberValue;

  private final LinkedList<IXmlAttribute> memberAttributes = LinkedList.createEmpty();

  private final LinkedList<IMutableXmlNode> memberChildNodes = LinkedList.createEmpty();

  /**
   * Creates a new {@link MutableXmlNode}.
   */
  private MutableXmlNode() {
  }

  /**
   * @return a new blank {@link MutableXmlNode}
   */
  public static MutableXmlNode createBlankMutableXmlNode() {
    return new MutableXmlNode();
  }

  /**
   * @param xmlNode
   * @return a new {@link MutableXmlNode} from the given xmlNode
   */
  public static MutableXmlNode fromXmlNode(final IXmlNode<?> xmlNode) {
    final var mutableXmlNode = new MutableXmlNode();

    if (xmlNode.hasName()) {
      mutableXmlNode.setName(xmlNode.getName());
    }

    mutableXmlNode.addAttributes(xmlNode.getAttributes());

    for (final var c : xmlNode.getStoredChildNodes()) {
      mutableXmlNode.addChildNode(fromXmlNode(c));
    }

    if (xmlNode.hasValue()) {
      mutableXmlNode.setValue(xmlNode.getValue());
    }

    return mutableXmlNode;
  }

  /**
   * @param mutableXmlNode
   * @param leadingTabulatorCount
   * @return a formatted string representation of the given mutableXmlNode with
   *         the given leadingTabulatorCount
   */
  private static String toFormattedString(final IMutableXmlNode mutableXmlNode, final int leadingTabulatorCount) {
    final var stringBuilder = new StringBuilder();

    stringBuilder
      .append(StringTool.createTabs(leadingTabulatorCount))
      .append('<')
      .append(mutableXmlNode.getName());

    if (mutableXmlNode.containsAttributes()) {
      stringBuilder
        .append(' ')
        .append(mutableXmlNode.getAttributes().toStringWithDelimiter(' '));
    }

    stringBuilder.append('>');

    if (mutableXmlNode.hasValue()) {
      if (!mutableXmlNode.hasMixedContent()) {
        stringBuilder.append(mutableXmlNode.getValue());
      } else {
        stringBuilder
          .append(CharacterCatalog.NEW_LINE)
          .append(StringTool.createTabs(leadingTabulatorCount + 1))
          .append(mutableXmlNode.getValue())
          .append(CharacterCatalog.NEW_LINE);

      }
    }

    if (mutableXmlNode.containsChildNodes()) {
      for (final var c : mutableXmlNode.getStoredChildNodes()) {
        stringBuilder
          .append(CharacterCatalog.NEW_LINE)
          .append(toFormattedString(c, leadingTabulatorCount + 1));
      }

      stringBuilder.append(CharacterCatalog.NEW_LINE);
    }

    if (mutableXmlNode.containsChildNodes()) {
      stringBuilder.append(StringTool.createTabs(leadingTabulatorCount));
    }

    stringBuilder
      .append("</")
      .append(mutableXmlNode.getName())
      .append('>');

    return stringBuilder.toString();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addAttribute(final IXmlAttribute attribute) {
    memberAttributes.addAtEnd(attribute);

    return this;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addAttributes(final Iterable<IXmlAttribute> attributes) {
    memberAttributes.addAtEnd(attributes);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addAttributes(final IXmlAttribute... attributes) {
    memberAttributes.addAtEnd(attributes);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMutableXmlNode addAttributeWithNameAndValue(final String name, final String value) {
    return addAttribute(XmlAttribute.withNameAndValue(name, value));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addChildNode(final IMutableXmlNode childNode) {
    memberChildNodes.addAtEnd(childNode);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addChildNodes(final IMutableXmlNode... childNodes) {
    memberChildNodes.addAtEnd(childNodes);

    return this;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public MutableXmlNode addChildNodes(final Iterable<IMutableXmlNode> childNodes) {
    memberChildNodes.addAtEnd(childNodes);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsAttributes() {
    return memberAttributes.containsAny();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsChildNodes() {
    return memberChildNodes.containsAny();
  }

  /**
   * @return the number of attributes of the current {@link MutableXmlNode}
   */
  public int getAttributeCount() {
    return memberAttributes.getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IXmlAttribute> getAttributes() {
    return memberAttributes;
  }

  /**
   * @return the number of child nodes of the current {@link MutableXmlNode}
   */
  public int getChildNodeCount() {
    return memberChildNodes.getCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    if (memberName == null) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.NAME);
    }

    return memberName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IMutableXmlNode> getStoredChildNodes() {
    return memberChildNodes;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getValue() {
    supposeHasValue();

    return memberValue;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasMixedContent() {
    return hasValue() && containsChildNodes();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasName() {
    return memberName != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasValue() {
    return memberValue != null;
  }

  /**
   * Removes the attributes of the current {@link MutableXmlNode}.
   * 
   * @return the current {@link MutableXmlNode}
   */
  public IMutableXmlNode removeAttributes() {
    memberAttributes.clear();

    return this;
  }

  /**
   * Removes the child nodes of the current {@link MutableXmlNode}.
   * 
   * @return the current {@link MutableXmlNode}
   */
  public IMutableXmlNode removeChildNodes() {
    memberChildNodes.clear();

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeName() {
    memberName = null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void removeValue() {
    memberValue = null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMutableXmlNode setName(final String name) {
    Validator.assertThat(name).thatIsNamed(LowerCaseVariableNameCatalog.NAME).isNotBlank();

    memberName = name;

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IMutableXmlNode setValue(final String value) {
    Validator.assertThat(value).isNotEmpty();

    memberValue = value;

    return this;
  }

  /**
   * @return a formatted {@link String} representation of the current
   *         {@link MutableXmlNode}
   */
  public String toFormattedString() {
    return toFormattedString(this, 0);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    final var stringBuilder = new StringBuilder();

    stringBuilder
      .append('<')
      .append(getName());

    if (containsAttributes()) {
      stringBuilder
        .append(' ')
        .append(getAttributes().toStringWithDelimiter(' '));
    }

    stringBuilder.append('>');

    if (hasValue()) {
      stringBuilder
        .append(getValue());
    }

    if (containsChildNodes()) {
      for (final var c : getStoredChildNodes()) {
        stringBuilder
          .append(c.toString());
      }
    }

    stringBuilder
      .append("</")
      .append(getName())
      .append('>');

    return stringBuilder.toString();
  }

  /**
   * @throws RuntimeException if the current {@link MutableXmlNode} does not have
   *                          a value
   */
  private void supposeHasValue() {
    if (!hasValue()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.VALUE);
    }
  }
}
