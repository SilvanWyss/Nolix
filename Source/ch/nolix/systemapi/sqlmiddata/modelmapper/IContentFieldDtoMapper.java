/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.sqlmiddata.modelmapper;

import ch.nolix.systemapi.middata.model.FieldDto;
import ch.nolix.systemapi.midschemainfo.model.ColumnInfoDto;

/**
 * @author Silvan Wyss
 */
public interface IContentFieldDtoMapper {
  /**
   * @param optionalStringRepresentedValue
   * @param optionalAdditionalValue
   * @param columnView
   * @return a new {@link FieldDto} from the given optionalStringRepresentedValue
   */
  FieldDto mapNullableStringRepresentedValueToContentFieldDto(
    String optionalStringRepresentedValue,
    String optionalAdditionalValue,
    ColumnInfoDto columnView);
}
