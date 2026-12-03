/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.style.model;

/**
 * @author Silvan Wyss
 */
public interface SelectingStyle {
  /**
   * @param selectorRole
   * @return true if the current {@link SelectingStyle} contains the given
   *         selectorRole, false otherwise
   */
  boolean containsSelectorRole(String selectorRole);

  /**
   * @return true if the current {@link SelectingStyle} contains selector roles,
   *         false otherwise
   */
  boolean containsSelectorRoles();

  /**
   * @param selectorToken
   * @return true if the current {@link SelectingStyle} contains the given
   *         selectorToken, false otherwise
   */
  boolean containsSelectorToken(String selectorToken);

  /**
   * @return true if the current {@link SelectingStyle} contains selector tokens,
   *         false otherwise
   */
  boolean containsSelectorTokens();

  /**
   * @param selectorId
   * @return true if the current {@link SelectingStyle} has the given selectorId,
   *         false otherwise
   */
  boolean hasSelectorId(String selectorId);

  /**
   * @param selectorType
   * @return true if the current {@link SelectingStyle} has the given
   *         selectorType, false otherwise
   */
  boolean hasSelectorType(Class<?> selectorType);

  /**
   * @param selectorType
   * @return true if the current {@link SelectingStyle} has the given
   *         selectorType, false otherwise
   */
  boolean hasSelectorType(String selectorType);
}
