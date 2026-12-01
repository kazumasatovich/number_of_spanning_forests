import org.junit.jupiter.api.Test;
import ru.leti.wise.task.graph.util.FileLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;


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

        assertEquals(2, actual);
    }

    @Test
    void baseAndCycle() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/base_and_cycle.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(6, actual);
    }

    @Test
    void nullGraphFiveVertexes() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/empty_graph.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(0, actual);
    }

    @Test
    void peterson() {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/Peterson.json");

        int actual = new NumberOfSpanningForests().run(graph);

        assertEquals(11000, actual);
    }
}
