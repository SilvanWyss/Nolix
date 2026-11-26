/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.math.stochastic;

/**
 * @author Silvan Wyss
 */
public interface IArModel {
  /**
   * @return the constant of this AR model
   */
  double getConstant();

  /**
   * @param index
   * @return the p coefficient at the given index of the current {@link IArModel}
   */
  double getPCoefficient(int index);

  /**
   * @return the p-order of this AR model
   */
  int getPOrder();
}
