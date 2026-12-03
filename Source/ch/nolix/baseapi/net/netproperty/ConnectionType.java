/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.netproperty;

/**
 * @author Silvan Wyss
 */
public enum ConnectionType {
  LOCAL(BaseConnectionType.LOCAL),
  SOCKET(BaseConnectionType.NET),
  WEB_SOCKET(BaseConnectionType.NET);

  private final BaseConnectionType baseType;

  /**
   * Creates a new {@link ConnectionType} with the given baseType.
   * 
   * @param baseType
   */
  ConnectionType(final BaseConnectionType baseType) {
    this.baseType = baseType;
  }

  /**
   * @return the {@link BaseConnectionType} of the current {@link ConnectionType}
   */
  public BaseConnectionType getBaseType() {
    return baseType;
  }
}
