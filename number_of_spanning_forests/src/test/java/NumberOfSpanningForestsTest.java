import org.junit.jupiter.api.Test;
import ru.leti.wise.task.graph.util.FileLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class NumberOfSpanningForestsTest {

    @Test
    void triangleHasThreeSpanningTrees() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/triangle.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(3, actual);
    }

    @Test
    void twoCompl() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/two_compl.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(48, actual);
    }

    @Test
    void treeAndBaseGraph() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/tree_and_base_graph.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(3, actual);
    }

    @Test
    void baseAndCycle() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/base_and_cycle.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(12, actual);
    }

    @Test
    void emptyGraphHasZeroSpanningForests() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/empty_graph.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(0, actual);
    }

    @Test
    void fiveIsolatedVerticesHaveOneSpanningForest() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/null_graph.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(1, actual);
    }

    @Test
    void peterson() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/Peterson.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(2000, actual);
    }

    @Test
    void singleVertexHasOneSpanningTree() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/single_vertex.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(1, actual);
    }

    @Test
    void singleEdgeHasOneSpanningTree() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/single_edge.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(1, actual);
    }

    @Test
    void loopsDoNotChangeTheTreeCount() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/tree_with_loops.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(1, actual);
    }

    @Test
    void weightedParallelTriangleHasFiveSpanningTrees() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/weighted_parallel_triangle.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(5, actual);
    }

    @Test
    void diamondWithSparseIdsHasEightSpanningTrees() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/diamond_sparse_ids.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(8, actual);
    }

    @Test
    void bridgedCyclesAndIsolateHaveTwelveSpanningForests() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/bridged_cycles_and_isolate.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(12, actual);
    }

    @Test
    void completeBipartiteK33HasEightyOneSpanningTrees() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/complete_bipartite_k3_3.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(81, actual);
    }

    @Test
    void countsSpanningTreesOfCompleteK10() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/complete_k10.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(100_000_000, actual);
    }

    @Test
    void rejectsDirectedTriangle() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/directed_triangle.json");

        assertThrows(IllegalArgumentException.class, () -> new NumberOfSpanningForests().run(graph));
    }

    @Test
    void completeK11ExceedsIntegerRange() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/complete_k11.json");

        assertThrows(ArithmeticException.class, () -> new NumberOfSpanningForests().run(graph));
    }

    @Test
    void twoCompleteK8ComponentsExceedIntegerRange() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/two_complete_k8.json");

        assertThrows(ArithmeticException.class, () -> new NumberOfSpanningForests().run(graph));
    }
}
