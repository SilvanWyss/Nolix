/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.control.grid;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PascalCaseVariableNameCatalog;
import ch.nolix.baseapi.generalstate.statemutation.Clearable;
import ch.nolix.system.element.mutableelement.AbstractMutableElementWithProperties;
import ch.nolix.system.element.valueproperty.OptionalValueProperty;
import ch.nolix.system.element.valueproperty.ValueProperty;
import ch.nolix.system.webgui.main.ControlFactory;
import ch.nolix.systemapi.webgui.main.Control;

/**
 * @author Silvan Wyss
 */
public final class GridCell extends AbstractMutableElementWithProperties implements Clearable {
  private static final String ROW_INDEX_HEADER = PascalCaseVariableNameCatalog.ROW_INDEX;

  private static final String COLUMN_INDEX_HEADER = PascalCaseVariableNameCatalog.COLUMN_INDEX;

  private static final String CONTROL_HEADER = "Control";

  private final ValueProperty<Integer> rowIndex = //
  ValueProperty.forIntWithNameAndDefaultValueAndSetter(ROW_INDEX_HEADER, 1, this::setRowIndex);

  private final ValueProperty<Integer> columnIndex = //
  ValueProperty.forIntWithNameAndDefaultValueAndSetter(COLUMN_INDEX_HEADER, 1, this::setColumnIndex);

  private final OptionalValueProperty<Control<?, ?>> control = //
  OptionalValueProperty.withNameAndSetterAndValueMapperAndSpecificationMapper(
    CONTROL_HEADER,
    this::setControl,
    ControlFactory::createControlFromSpecification,
    Control::getSpecification);

  /**
   * Creates a new {@link GridCell}.
   */
  private GridCell() {
  }

  /**
   * @param specification
   * @return a new {@link GridCell} from the given specification
   * @throws RuntimeException if the given specification does not represent a
   *                          {@link GridCell}
   */
  public static GridCell fromSpecification(final Node<?> specification) {
    final var cell = new GridCell();
    cell.resetFromSpecification(specification);

    return cell;
  }

  /**
   * @param rowIndex
   * @param columnIndex
   * @return a new empty {@link GridCell} with the given one-based rowIndex and
   *         columnIndex
   */
  public static GridCell withOneBasedRowIndexAndColumnIndex(final int rowIndex, final int columnIndex) {
    final var cell = new GridCell();
    cell.setRowIndex(rowIndex);
    cell.setColumnIndex(columnIndex);

    return cell;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    control.clear();
  }

  /**
   * @return the one-based column index of the current {@link GridCell}
   */
  public int getColumnIndex() {
    return columnIndex.getStoredValue();
  }

  /**
   * @return the one-based row index of the current {@link GridCell}
   */
  public int getRowIndex() {
    return rowIndex.getStoredValue();
  }

  /**
   * @return the control of the current {@link GridCell}
   * @throws RuntimeException if the current {@link GridCell} is empty
   */
  public Control<?, ?> getStoredControl() {
    return control.getStoredValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEmpty() {
    return control.isEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    clear();
  }

  /**
   * Sets the given control to the current {@link GridCell}.
   * 
   * @param control
   */
  public void setControl(final Control<?, ?> control) {
    this.control.setValue(control);
  }

  /**
   * Sets the given columnIndex to the current {@link GridCell}.
   * 
   * @param columnIndex
   * @throws RuntimeException if the given columnIndex is not positive
   */
  private void setColumnIndex(final int columnIndex) {
    Validator.assertThat(columnIndex).thatIsNamed(LowerCaseVariableNameCatalog.COLUMN_INDEX).isPositive();

    this.columnIndex.setValue(columnIndex);
  }

  /**
   * Sets the given rowIndex to the current {@link GridCell}.
   * 
   * @param rowIndex
   * @throws RuntimeException if the given rowIndex is not positive
   */
  private void setRowIndex(final int rowIndex) {
    Validator.assertThat(rowIndex).thatIsNamed(LowerCaseVariableNameCatalog.ROW_INDEX).isPositive();

    this.rowIndex.setValue(rowIndex);
  }
}
