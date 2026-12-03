/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.grid;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.web.htmlmodel.HtmlElement;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.web.htmlcatalog.HtmlElementTypeCatalog;
import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;
import ch.nolix.systemapi.control.grid.IGrid;

/**
 * @author Silvan Wyss
 */
public final class GridHtmlBuilderHelper {
  /**
   * Prevents that an instance of the {@link GridHtmlBuilderHelper} can be
   * created.
   */
  private GridHtmlBuilderHelper() {
  }

  /**
   * @param control
   * @return a new {@link HtmlElement} for the table of the given control
   */
  public static HtmlElement createHtmlElementForTableOfGrid(final IGrid control) {
    final var type = HtmlElementTypeCatalog.TABLE;
    final var childElement = GridHtmlBuilderHelper.createHtmlElementForTableBodyOfGrid(control);

    return HtmlElement.withTypeAndChildElement(type, childElement);
  }

  /**
   * @param grid
   * @return a new {@link HtmlElement} for the table body of the given grid
   */
  public static HtmlElement createHtmlElementForTableBodyOfGrid(final IGrid grid) {
    final var type = HtmlElementTypeCatalog.TBODY;
    final var childElement = createHtmlElementsForChildControlsOfGrid(grid);

    return HtmlElement.withTypeAndChildElements(type, childElement);
  }

  /**
   * @param grid
   * @return new HTML elements for the rows of the given grid
   */
  private static ExtendedIterable<IHtmlElement> createHtmlElementsForChildControlsOfGrid(final IGrid grid) {
    final ILinkedList<IHtmlElement> htmlElements = LinkedList.createEmpty();
    final var rowCount = grid.getRowCount();

    for (var r = 1; r <= rowCount; r++) {
      htmlElements.addAtEnd(createHtmlElementForRowOfGrid(grid, r));
    }

    return htmlElements;
  }

  /**
   * @param grid
   * @param rowIndex
   * @return a new HTML element for the row with the given rowIndex of the given
   *         grid
   */
  private static HtmlElement createHtmlElementForRowOfGrid(final IGrid grid, final int rowIndex) {
    final var type = HtmlElementTypeCatalog.TR;
    final var childElements = createHtmlElementsForCellsOfRowOfGrid(grid, rowIndex);

    return HtmlElement.withTypeAndChildElements(type, childElements);
  }

  /**
   * @param grid
   * @param rowIndex
   * @return new HTML elements for the cells of the row with the given rowIndex
   *         of the given grid
   */
  private static ExtendedIterable<IHtmlElement> createHtmlElementsForCellsOfRowOfGrid(
    final IGrid grid,
    final int rowIndex) {
    final ILinkedList<IHtmlElement> htmlElements = LinkedList.createEmpty();
    final var columnCount = grid.getColumnCount();

    for (var c = 1; c <= columnCount; c++) {
      htmlElements.addAtEnd(createHtmlElementForCellOfGrid(grid, rowIndex, c));
    }

    return htmlElements;
  }

  /**
   * @param grid
   * @param rowIndex
   * @param columnIndex
   * @return a new HTML element for the cell at the given rowIndex and the given
   *         columnIndex of the given grid
   */
  private static HtmlElement createHtmlElementForCellOfGrid(
    final IGrid grid,
    final int rowIndex,
    final int columnIndex) {
    final var type = HtmlElementTypeCatalog.TD;

    if (grid.containsControlAtOneBasedRowAndColumnIndex(rowIndex, columnIndex)) {
      final var childControl = grid.getStoredChildControlAtOneBasedRowAndColumnIndex(rowIndex, columnIndex);
      final var childElement = childControl.getHtml();

      return HtmlElement.withTypeAndChildElement(type, childElement);
    }

    return HtmlElement.withType(type);
  }
}
