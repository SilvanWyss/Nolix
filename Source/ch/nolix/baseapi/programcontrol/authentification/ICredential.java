/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.programcontrol.authentification;

/**
 * @author Silvan Wyss
 */
public interface ICredential {
  /**
   * @return the login name of the current {@link ICredential}
   */
  String getLoginName();

  /**
   * @return the password of the current {@link ICredential}
   */
  String getPassword();
}
