/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.webgui.html;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.systemapi.webgui.html.IHtmlElementEvent;

//record
public record HtmlElementEvent(String htmlElementId, String htmlEvent) implements IHtmlElementEvent {
  /**
   * @param htmlElementId
   * @param htmlEvent
   * @return a new {@link HtmlElementEvent} with the given htmlElementId and
   *         htmlEvent
   */
  public static HtmlElementEvent withHtmlElementIdAndHtmlEvent(final String htmlElementId, final String htmlEvent) {
    return new HtmlElementEvent(htmlElementId, htmlEvent);
  }

  /**
   * Creates a new {@link HtmlElementEvent} with the given htmlElementId and
   * htmlEvent.
   * 
   * @param htmlElementId
   * @param htmlEvent
   */
  public HtmlElementEvent( // NOSONAR: This constructor does more than the default one.
    final String htmlElementId,
    final String htmlEvent) {
    Validator.assertThat(htmlElementId).thatIsNamed("HTML element id").isNotBlank();
    Validator.assertThat(htmlEvent).thatIsNamed("HTML event").isNotBlank();

    this.htmlElementId = htmlElementId;
    this.htmlEvent = htmlEvent;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHtmlElementId() {
    return htmlElementId;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHtmlEvent() {
    return htmlEvent;
  }
}
