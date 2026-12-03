/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.chainednode;

import ch.nolix.baseapi.document.chainednode.ChainedNode;

/**
 * @author Silvan Wyss
 */
public final class ChainedNodeComparator {
  /**
   * Prevents that an instance of the {@link ChainedNodeComparator} can be
   * created.
   */
  private ChainedNodeComparator() {
  }

  /**
   * @param chainedNode1
   * @param chainedNode2
   * @return true if the given chainedNode1 and chainedNode2 are equal, false
   *         otherwise
   */
  public static boolean areEqual(final ChainedNode chainedNode1, final ChainedNode chainedNode2) {
    if (chainedNode1 == null) {
      return chainedNode2 == null;
    }

    return //
    chainedNode2 != null
    && areEqualWhenNotNull(chainedNode1, chainedNode2);
  }

  /**
   * @param chainedNode1
   * @param chainedNode2
   * @return true if the given chainedNode1 and the given chainedNode2 are equal
   *         for the case that they are not null, false otherwise
   */
  private static boolean areEqualWhenNotNull(final ChainedNode chainedNode1, final ChainedNode chainedNode2) {
    return //
    canEqualBecauseOfHeaderWhenNotNull(chainedNode1, chainedNode2)
    && canEqualBecauseOfChildNodesWhenNotNull(chainedNode1, chainedNode2);
  }

  /**
   * @param chainedNode1
   * @param chainedNode2
   * @return true if the given chainedNode1 and the given chainedNode2 can be
   *         equal because of their header for the case that they are not null,
   *         false otherwise
   */
  private static boolean canEqualBecauseOfHeaderWhenNotNull(
    final ChainedNode chainedNode1,
    final ChainedNode chainedNode2) {
    if (!chainedNode1.hasHeader()) {
      return !chainedNode2.hasHeader();
    }

    return chainedNode2.hasHeader(chainedNode1.getHeader());
  }

  /**
   * @param chainedNode1
   * @param chainedNode2
   * @return true if the given chainedNode1 and the given chainedNode2 can be
   *         equal because of their child nodes for the case that they are not
   *         null, false otherwise
   */
  private static boolean canEqualBecauseOfChildNodesWhenNotNull(
    final ChainedNode chainedNode1,
    final ChainedNode chainedNode2) {
    return chainedNode1.getChildNodes().containsExactlyAllEqualInSameOrder(chainedNode2.getChildNodes());
  }
}
