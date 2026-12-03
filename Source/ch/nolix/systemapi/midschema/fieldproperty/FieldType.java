/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.midschema.fieldproperty;

import ch.nolix.baseapi.document.node.Node;
import ch.nolix.systemapi.database.databaseproperty.Cardinality;

/**
 * @author Silvan Wyss
 */
public enum FieldType {
  VALUE_FIELD(BaseFieldType.BASE_VALUE_FIELD, Cardinality.TO_ONE),
  OPTIONAL_VALUE_FIELD(BaseFieldType.BASE_VALUE_FIELD, Cardinality.TO_ONE_OR_NONE),
  MULTI_VALUE_FIELD(BaseFieldType.BASE_VALUE_FIELD, Cardinality.TO_MANY),
  REFERENCE(BaseFieldType.BASE_REFERENCE, Cardinality.TO_ONE),
  OPTIONAL_REFERENCE(BaseFieldType.BASE_REFERENCE, Cardinality.TO_ONE_OR_NONE),
  MULTI_REFERENCE(BaseFieldType.BASE_REFERENCE, Cardinality.TO_MANY),
  BACK_REFERENCE(BaseFieldType.BASE_BACK_REFERENCE, Cardinality.TO_ONE),
  OPTIONAL_BACK_REFERENCE(BaseFieldType.BASE_BACK_REFERENCE, Cardinality.TO_ONE_OR_NONE),
  MULTI_BACK_REFERENCE(BaseFieldType.BASE_BACK_REFERENCE, Cardinality.TO_MANY);

  private final BaseFieldType baseType;

  private final Cardinality cardinality;

  /**
   * Creates a new {@link FieldType} with the given baseType and cardinality.
   * 
   * @param baseType
   * @param cardinality
   */
  FieldType(final BaseFieldType baseType, final Cardinality cardinality) {
    this.baseType = baseType;
    this.cardinality = cardinality;
  }

  /**
   * @param specification
   * @return the {@link FieldType} the given specification represents
   * @throws RuntimeException if the given specification does not represent a
   *                          {@link FieldType}
   */
  public static FieldType fromSpecification(final Node<?> specification) {
    return valueOf(specification.getSingleChildNodeHeader());
  }

  /**
   * @return the {@link BaseFieldType} of the current {@link FieldType}
   */
  public BaseFieldType getBaseType() {
    return baseType;
  }

  /**
   * @return the {@link Cardinality} of the current {@link FieldType}
   */
  public Cardinality getCardinality() {
    return cardinality;
  }
}
