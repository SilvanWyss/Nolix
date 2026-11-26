/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.net.clientserver;

/**
 * @author Silvan Wyss
 */
public interface ISslServerPage {
  /**
   * @return the domain of the current {@link ISslServerPage}
   */
  String getDomain();

  /**
   * @return the port of the current {@link ISslServerPage}
   */
  int getPort();
}
