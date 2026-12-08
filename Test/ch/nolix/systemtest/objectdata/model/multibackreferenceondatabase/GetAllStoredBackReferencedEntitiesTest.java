/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemtest.objectdata.model.multibackreferenceondatabase;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.system.objectdata.adapter.NodeDataAdapter;
import ch.nolix.system.objectdata.model.AbstractEntity;
import ch.nolix.system.objectdata.model.EntityTypeSet;
import ch.nolix.system.objectdata.model.MultiBackReference;
import ch.nolix.system.objectdata.model.Reference;

/**
 * @author Silvan Wyss
 */
final class GetAllStoredBackReferencedEntitiesTest {
  private static final class Plane extends AbstractEntity {
    public final MultiBackReference<Flight> flights = //
    MultiBackReference.forBackReferencedFieldNameAndBackReferenceableEntityTypes("plane", Flight.class);

    public Plane() {
      initialize();
    }
  }

  private static final class Flight extends AbstractEntity {
    public final Reference<Plane> plane = Reference.forEntityTypes(Plane.class);

    public Flight() {
      initialize();
    }
  }

  @Test
  void testCase_getAllStoredBackReferencedEntities_whenIsNewAndEmpty() {
    // setup step 1: create nodeDatabase.
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Plane.class, Flight.class);

    // setup step 2: Creates and inserts plane.
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var a320 = new Plane();
    nodeDataAdapter.insertEntity(a320);

    // execute
    final var result = a320.flights.getAllStoredBackReferencedEntities();

    // verify
    assertThat(result).isEmpty();
  }

  @Test
  void testCase_getAllStoredBackReferencedEntities_whenIsNewAndNotEmpty() {
    // setup step 1: create nodeDatabase.
    final var nodeDatabase = MutableNode.createEmpty();
    final var schema = EntityTypeSet.withEntityType(Plane.class, Flight.class);

    // setup step 2: Creates and inserts planes and flights.
    final var nodeDataAdapter = NodeDataAdapter.forNodeDatabase(nodeDatabase).withName("my_database").andSchema(schema);
    final var a320 = new Plane();
    nodeDataAdapter.insertEntity(a320);
    final var fx2650 = new Flight();
    fx2650.plane.setEntity(a320);
    nodeDataAdapter.insertEntity(fx2650);
    final var fx2651 = new Flight();
    fx2651.plane.setEntity(a320);
    nodeDataAdapter.insertEntity(fx2651);

    // execute
    final var result = a320.flights.getAllStoredBackReferencedEntities();

    // verify
    assertThat(result).containsExactly(fx2650, fx2651);
  }
}
