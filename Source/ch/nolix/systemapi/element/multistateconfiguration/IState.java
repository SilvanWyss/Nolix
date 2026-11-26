/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.element.multistateconfiguration;

/**
 * @author Silvan Wyss
 * @param <S> the type of the {@link Enum} representation of a {@link IState}.
 */
public interface IState<S extends Enum<S>> {
  /**
   * @return the enum value of the current {@link IState}
   */
  S getEnumValue();

  /**
   * @return the index of the current {@link IState}
   */
  int getIndex();

  /**
   * @return the qualifying prefix of the current {@link IState}
   */
  String getQualifyingPrefix();

  /**
   * @param enumValue
   * @return true if the current {@link IState} has the given enumValue, false
   *         otherwise
   */
  boolean hasEnumValue(S enumValue);
}
