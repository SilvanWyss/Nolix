/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.system.objectdata.modelsearcher.EntitySearcher;
import ch.nolix.systemapi.objectdata.model.BaseBackReference;
import ch.nolix.systemapi.objectdata.model.BaseReference;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public final class BaseReferenceUpdater {
  private static final EntitySearcher ENTITY_SEARCHER = new EntitySearcher();

  /**
   * Prevents that an instance of the {@link BaseReferenceUpdater} can be
   * created.
   */
  private BaseReferenceUpdater() {
  }

  /**
   * Updates the {@link BaseBackReference} of the given entity, that can reference
   * back the given baseReference, if there is such a {@link BaseBackReference},
   * for the case that the given entity is added to or set to the given
   * baseReference.
   * 
   * @param baseReference
   * @param entity
   * @param <E>           the type of the given entity
   */
  public static <E extends Entity> void ofBaseReferenceUpdatePotentialBaseBackReferenceForAddOrSetEntity(
    final BaseReference baseReference,
    final E entity) {
    final var baseBackReference = //
    ENTITY_SEARCHER.getOptionalStoredBaseBackReferenceWhoCanBackReferenceTheBaseReference(
      entity,
      baseReference);

    baseBackReference.ifPresent(bbr -> toBaseBackReferenceAddOrSetEntity(bbr, baseReference.getStoredParentEntity()));
  }

  /**
   * Adds or sets the given entity to the given baseBackReference according to
   * its type.
   * 
   * @param baseBackReference
   * @param entity
   */
  private static void toBaseBackReferenceAddOrSetEntity(
    final BaseBackReference baseBackReference,
    final Entity entity) {
    final var type = baseBackReference.getType();

    switch (type) {
      case BACK_REFERENCE:
        final var backReference = (BackReference<?>) baseBackReference;
        backReference.setBackReferencedEntityOnly(entity);
        break;
      case OPTIONAL_BACK_REFERENCE:
        final var optionalBackReference = (OptionalBackReference<?>) baseBackReference;
        optionalBackReference.setBackReferencedEntityOnly(entity);
        break;
      case MULTI_BACK_REFERENCE:
        final var multiBackReference = (MultiBackReference<?>) baseBackReference;
        multiBackReference.addBackReferencedEntity(entity);
        break;
      default:
        throw InvalidArgumentException.forArgument(type);
    }
  }
}
