/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.senderandreceiverserverprotocol;

/**
 * @author Silvan Wyss
 */
public final class MessagePrefixCatalog {
  public static final String TARGET_MESSAGE = "T";

  public static final String DEFAULT_TARGET_MESSAGE = "A";

  public static final String CONTENT_MESSAGE = "M";

  public static final String CLOSE_MESSAGE = "C";

  /**
   * Prevents that an instance of the {@link MessagePrefixCatalog} can be
   * created.
   */
  private MessagePrefixCatalog() {
  }
}
