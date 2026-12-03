/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlschema.statementcreator;

import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;
import ch.nolix.systemapi.sqlschema.model.ColumnConstraintDto;
import ch.nolix.systemapi.sqlschema.model.ColumnDto;
import ch.nolix.systemapi.sqlschema.model.DataTypeDto;

/**
 * @author Silvan Wyss
 */
public final class StatementCreatorHelper {
  /**
   * Prevents that an instance of the {@link StatementCreatorHelper} can be
   * created.
   */
  private StatementCreatorHelper() {
  }

  /**
   * @param column
   * @return the SQL representation of the given column
   */
  public static String getColumnAsSql(final ColumnDto column) {
    var sql = column.name() + " " + getDataTypeAsSql(column.dataType());

    if (column.constraints().containsAny()) {
      sql += getConstraintsAsSql(column);
    }

    return sql;
  }

  /**
   * @param constraint
   * @return the SQL of the given constraint
   */
  private static String getConstraintAsSql(final ColumnConstraintDto constraint) {
    var sql = constraint.constraint().toString().replace(StringCatalog.UNDERSCORE, StringCatalog.SPACE);

    if (constraint.parameters().containsAny()) {
      getConstraintParametersAsSql(constraint);
    }

    return sql;
  }

  /**
   * @param column
   * @return the SQL of the constraints of the given column
   */
  private static String getConstraintsAsSql(final ColumnDto column) {
    return column.constraints().getViewOf(StatementCreatorHelper::getConstraintAsSql).toStringWithDelimiter(",");
  }

  /**
   * @param constraint
   * @return the SQL of the parameters of the given constraint
   */
  private static String getConstraintParametersAsSql(final ColumnConstraintDto constraint) {
    return "(" + constraint.parameters().toStringWithDelimiter(",") + ")";
  }

  /**
   * @param dataType
   * @return the SQL of the given dataType
   */
  private static String getDataTypeAsSql(final DataTypeDto dataType) {
    final var parameter = dataType.optionalParameter();

    if (parameter != null) {
      return dataType.name() + "(" + parameter + ")";
    }

    return dataType.name();
  }
}
