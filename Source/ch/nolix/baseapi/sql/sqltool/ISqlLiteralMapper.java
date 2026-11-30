/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.sql.sqltool;

/**
 * @author Silvan Wyss
 */
public interface ISqlLiteralMapper {
  /**
   * @param optionalValueString
   * @return a SQL literal for the given optionalValueString
   */
  String mapNullableValueStringToSqlLiteral(String optionalValueString);
}
