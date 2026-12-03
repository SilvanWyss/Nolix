/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.imagecontrol;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.web.htmlmodel.HtmlAttribute;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.web.htmlcatalog.HtmlAttributeNameCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlAttribute;
import ch.nolix.systemapi.control.imagecontrol.IImageControl;

/**
 * @author Silvan Wyss
 */
public final class ImageControlHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link ImageControlHtmlBuilderHelper} can
   * be created.
   */
  private ImageControlHtmlBuilderHelper() {
  }

  /**
   * @param imageControl
   * @return new {@link IHtmlAttribute}s for the given imageControl
   */
  public static ExtendedIterable<IHtmlAttribute> createHtmlAttributesForImageControl(final IImageControl imageControl) {
    final ILinkedList<IHtmlAttribute> htmlAttributes = LinkedList.createEmpty();

    if (imageControl.containsAny()) {
      final var srcAttribute = //
      HtmlAttribute.withNameAndValue(
        HtmlAttributeNameCatalog.SRC,
        "data:image/jpeg;base64," + imageControl.getStoredImage().toBase64Jpg());

      htmlAttributes.addAtEnd(srcAttribute);
    }

    final var altAttribute = //
    HtmlAttribute.withNameAndValue(HtmlAttributeNameCatalog.ALT, imageControl.getAlternateText());

    htmlAttributes.addAtEnd(altAttribute);

    return htmlAttributes;
  }
}
