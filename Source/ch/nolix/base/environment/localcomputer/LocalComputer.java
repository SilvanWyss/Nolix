/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.localcomputer;

import java.net.InetAddress;
import java.net.UnknownHostException;

import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;

/**
 * @author Silvan Wyss
 */
public final class LocalComputer {
  /**
   * Prevents that an instance of the {@link LocalComputer} can be created.
   */
  private LocalComputer() {
  }

  /**
   * @return the LAN IP of the local computer
   */
  public static String getLanIp() {
    try {
      return InetAddress.getLocalHost().getHostAddress();
    } catch (final UnknownHostException unknownHostException) {
      throw WrapperException.forError(unknownHostException);
    }
  }
}
