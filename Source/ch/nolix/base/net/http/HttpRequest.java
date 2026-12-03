/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.net.http;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

public record HttpRequest(String content) {
  public static final String ACCEPT_HEADER = "Accept";

  public static final String CONTENT_TYPE_HEADER = "Content-Type";

  public static final String HOST_HEADER = "Host";

  public static final String HTTP_HEADER = "HTTP";

  /**
   * @param lines
   * @return true if the given lines can be a {@link HttpRequest}, false otherwise
   */
  public static boolean canBe(final ExtendedIterable<String> lines) {
    return //
    lines.containsMatching(l -> l.contains(HTTP_HEADER))
    && lines.containsMatching(l -> l.contains(HOST_HEADER))
    && lines.containsMatching(l -> l.contains(ACCEPT_HEADER + ": text/html"));
  }

  /**
   * Creates a new {@link HttpRequest} with the given content.
   * 
   * @param content
   */
  public HttpRequest(final String content) { // NOSONAR: This constructor does more than the default one.
    Validator.assertThat(content).thatIsNamed(LowerCaseVariableNameCatalog.CONTENT).isNotBlank();

    this.content = content;
  }

  /**
   * @return the content of the current {@link HttpRequest}
   */
  public String getContent() {
    return content;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return HTTP_HEADER + "\n";
  }
}
