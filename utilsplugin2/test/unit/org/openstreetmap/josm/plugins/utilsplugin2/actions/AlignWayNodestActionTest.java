// License: GPL. For details, see LICENSE file.
package org.openstreetmap.josm.plugins.utilsplugin2.actions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openstreetmap.josm.TestUtils;
import org.openstreetmap.josm.data.UndoRedoHandler;
import org.openstreetmap.josm.data.coor.LatLon;
import org.openstreetmap.josm.data.osm.DataSet;
import org.openstreetmap.josm.data.osm.Node;
import org.openstreetmap.josm.data.osm.Way;
import org.openstreetmap.josm.gui.MainApplication;
import org.openstreetmap.josm.gui.layer.OsmDataLayer;
import org.openstreetmap.josm.testutils.annotations.Main;
import org.openstreetmap.josm.testutils.annotations.Projection;

/**
 * Test class for {@link SplitObjectAction}
 */
@Main
@Projection
class AlignWayNodesActionTest {

    @Test
    void testAlignOneNode() {
        final Way w = TestUtils.newWay("", new Node(new LatLon(0.123, 0.112)),
                new Node(new LatLon(0.124, 0.113)), new Node(new LatLon(0.125, 0.111)));
        DataSet ds = new DataSet();
        OsmDataLayer layer = new OsmDataLayer(ds, "", null);
  
        for (Node n : w.getNodes()) {
            ds.addPrimitive(n);
        }
        ds.addPrimitive(w);
        assertTrue(ds.getSelected().isEmpty());
        ds.setSelected(w.getNode(1));
        MainApplication.getLayerManager().addLayer(layer);
        new AlignWayNodesAction().actionPerformed(null);
        assertEquals(1, UndoRedoHandler.getInstance().getUndoCommands().size());
    }

    @Test
    void testNonRegression25198() {
        final Way w = TestUtils.newWay("", new Node(new LatLon(0.123, 0.112)),
                new Node(new LatLon(0.124, 0.113)), new Node(new LatLon(0.125, 0.112)));
        DataSet ds = new DataSet();
        OsmDataLayer layer = new OsmDataLayer(ds, "", null);
  
        for (Node n : w.getNodes()) {
            ds.addPrimitive(n);
        }
        ds.addPrimitive(w);
        assertTrue(ds.getSelected().isEmpty());
        ds.setSelected(w.getNode(1));
        MainApplication.getLayerManager().addLayer(layer);
        new AlignWayNodesAction().actionPerformed(null);
        assertEquals(1, UndoRedoHandler.getInstance().getUndoCommands().size());
    }

}
