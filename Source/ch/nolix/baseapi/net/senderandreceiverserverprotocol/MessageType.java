/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.senderandreceiverserverprotocol;

/**
 * @author Silvan Wyss
 */
public enum MessageType {
  TARGET_MESSAGE(MessagePrefixCatalog.TARGET_MESSAGE),
  DEFAULT_TARGET_MESSAGE(MessagePrefixCatalog.DEFAULT_TARGET_MESSAGE),
  CONTENT_MESSAGE(MessagePrefixCatalog.CONTENT_MESSAGE),
  CLOSE_MESSAGE(MessagePrefixCatalog.CLOSE_MESSAGE);

  private final String prefix;

  /**
   * Creates a new {@link MessageType} with the given prefix.
   * 
   * @param prefix
   */
  MessageType(final String prefix) {
    this.prefix = prefix;
  }

  /**
   * @param prefix
   * @return the {@link MessageType} with the given prefix
   * @throws RuntimeException if there is not a {@link MessageType} with the given
   *                          prefix
   */
  public static MessageType forPrefix(final String prefix) {
    return //
    switch (prefix) {
      case MessagePrefixCatalog.TARGET_MESSAGE ->
        TARGET_MESSAGE;
      case MessagePrefixCatalog.DEFAULT_TARGET_MESSAGE ->
        DEFAULT_TARGET_MESSAGE;
      case MessagePrefixCatalog.CONTENT_MESSAGE ->
        CONTENT_MESSAGE;
      case MessagePrefixCatalog.CLOSE_MESSAGE ->
        CLOSE_MESSAGE;
      default ->
        throw new IllegalArgumentException("The given prefix '" + prefix + "' is not valid.");
    };
  }

  /**
   * @return the prefix of the current {@link MessageType}
   */
  public String getPrefix() {
    return prefix;
  }
}
