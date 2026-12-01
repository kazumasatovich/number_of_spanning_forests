import ru.leti.wise.task.graph.model.Edge;
import ru.leti.wise.task.graph.model.Graph;
import ru.leti.wise.task.graph.model.Vertex;
import ru.leti.wise.task.plugin.graph.GraphCharacteristic;

import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NumberOfSpanningForests implements GraphCharacteristic {

    @Override
    public int run(Graph graph) {
        if (graph.isDirect()) {
            throw new IllegalArgumentException("Graph must be undirected");
        }

        List<Vertex> vertices = graph.getVertexList();
        int n = vertices.size();
        if (n == 0) {
            return 0;
        }

        Map<Integer, Integer> indexById = new HashMap<>();
        List<Set<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            indexById.put(vertices.get(i).getId(), i);
            adjacency.add(new HashSet<>());
        }

        long[][] laplacian = new long[n][n];
        for (Edge edge : graph.getEdgeList()) {
            Integer source = indexById.get(edge.getSource());
            Integer target = indexById.get(edge.getTarget());
            if (source == null || target == null) {
                throw new IllegalArgumentException("Edge refers to an unknown vertex");
            }
            if (source.equals(target)) {
                continue;
            }

            adjacency.get(source).add(target);
            adjacency.get(target).add(source);

            laplacian[source][source]++;
            laplacian[target][target]++;
            laplacian[source][target]--;
            laplacian[target][source]--;
        }

        boolean[] visited = new boolean[n];
        BigInteger result = BigInteger.ONE;

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }

            List<Integer> component = collectComponent(i, adjacency, visited);
            if (component.size() == 1) {
                continue;
            }

            int size = component.size() - 1;
            BigInteger[][] minor = new BigInteger[size][size];
            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    int sourceRow = component.get(row);
                    int sourceColumn = component.get(column);
                    minor[row][column] = BigInteger.valueOf(
                            laplacian[sourceRow][sourceColumn]
                    );
                }
            }

            result = result.multiply(determinant(minor));
        }

        return result.intValueExact();
    }

    private static List<Integer> collectComponent(
            int start,
            List<Set<Integer>> adjacency,
            boolean[] visited
    ) {
        List<Integer> component = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            component.add(current);
            for (int neighbor : adjacency.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }
        return component;
    }

    private static BigInteger determinant(BigInteger[][] matrix) {
        int n = matrix.length;
        if (n == 0) {
            return BigInteger.ONE;
        }

        BigInteger[][] a = new BigInteger[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = matrix[i][j];
            }
        }

        BigInteger previousPivot = BigInteger.ONE;
        int sign = 1;

        for (int k = 0; k < n - 1; k++) {
            int pivotRow = k;
            while (pivotRow < n && a[pivotRow][k].signum() == 0) {
                pivotRow++;
            }
            if (pivotRow == n) {
                return BigInteger.ZERO;
            }
            if (pivotRow != k) {
                BigInteger[] temporary = a[k];
                a[k] = a[pivotRow];
                a[pivotRow] = temporary;
                sign = -sign;
            }

            BigInteger pivot = a[k][k];
            for (int i = k + 1; i < n; i++) {
                for (int j = k + 1; j < n; j++) {
                    BigInteger numerator = a[i][j].multiply(pivot)
                            .subtract(a[i][k].multiply(a[k][j]));
                    a[i][j] = numerator.divide(previousPivot);
                }
            }
            for (int i = k + 1; i < n; i++) {
                a[i][k] = BigInteger.ZERO;
            }
            previousPivot = pivot;
        }

        return a[n - 1][n - 1].multiply(BigInteger.valueOf(sign));
    }
}