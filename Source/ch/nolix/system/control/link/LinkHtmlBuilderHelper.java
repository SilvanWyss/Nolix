/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.link;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.web.htmlmodel.HtmlAttribute;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.web.htmlcatalog.HtmlAttributeNameCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlAttribute;
import ch.nolix.systemapi.control.link.ILink;
import ch.nolix.systemapi.control.link.LinkTarget;

/**
 * @author Silvan Wyss
 */
public final class LinkHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link LinkHtmlBuilderHelper} can be
   * created.
   */
  private LinkHtmlBuilderHelper() {
  }

  /**
   * @param control
   * @return new {@link IHtmlAttribute}s for the given control
   */
  public static ExtendedIterable<? extends IHtmlAttribute> createHtmlAttributesForControl(final ILink control) {
    final ILinkedList<IHtmlAttribute> htmlAttributes = LinkedList.createEmpty();

    htmlAttributes.addAtEnd(createTargetHtmlAttributeForControl(control));

    if (control.hasUrl()) {
      htmlAttributes.addAtEnd(HtmlAttribute.withNameAndValue("href", control.getUrl()));
    }

    return htmlAttributes;
  }

  /**
   * @param control
   * @return a new target HTML attribute for the target of the given control
   */
  private static HtmlAttribute createTargetHtmlAttributeForControl(final ILink control) {
    final var target = control.getTarget();

    return createTargetHtmlAttributeForTarget(target);
  }

  /**
   * @param target
   * @return a new target HTML attribute for the given target
   */
  private static HtmlAttribute createTargetHtmlAttributeForTarget(final LinkTarget target) {
    return //
    switch (target) {
      case CURRENT_TAB ->
        HtmlAttribute.withNameAndValue(HtmlAttributeNameCatalog.TARGET, "_self");
      case NEW_TAB ->
        HtmlAttribute.withNameAndValue(HtmlAttributeNameCatalog.TARGET, "_blank");
      default ->
        throw InvalidArgumentException.forArgumentAndArgumentName(target, LowerCaseVariableNameCatalog.TARGET);
    };
  }
}
