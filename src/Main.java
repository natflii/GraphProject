import collections.CustomArrayList;
import collections.CustomLinkedList;
import collections.CustomList;
import graph.Graph;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Graph<String> graph = new Graph<>();

    public static void main(String[] args) {
        System.out.println("=== ИНТЕРАКТИВНАЯ СИСТЕМА РАБОТЫ С ГРАФОМ ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1 -> addVertex();
                case 2 -> addEdge();
                case 3 -> removeVertex();
                case 4 -> removeEdge();
                case 5 -> showAdjacent();
                case 6 -> doDFS();
                case 7 -> doBFS();
                case 8 -> showGraphInfo();
                case 0 -> {
                    running = false;
                    System.out.println("Выход из программы...");
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1. Добавить вершину");
        System.out.println("2. Добавить ребро");
        System.out.println("3. Удалить вершину");
        System.out.println("4. Удалить ребро");
        System.out.println("5. Показать смежные вершины");
        System.out.println("6. Обход в глубину (DFS)");
        System.out.println("7. Обход в ширину (BFS)");
        System.out.println("8. Информация о графе");
        System.out.println("0. Выход");
        System.out.println("====================");
    }

    private static void addVertex() {
        System.out.print("Введите название вершины: ");
        String vertex = scanner.nextLine().trim();

        if (vertex.isEmpty()) {
            System.out.println("Ошибка: название вершины не может быть пустым!");
            return;
        }

        try {
            graph.addVertex(vertex);
            System.out.println("Вершина '" + vertex + "' успешно добавлена!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void addEdge() {
        System.out.print("Введите начальную вершину: ");
        String from = scanner.nextLine().trim();

        System.out.print("Введите конечную вершину: ");
        String to = scanner.nextLine().trim();

        int weight = getIntInput("Введите вес ребра: ");

        if (from.isEmpty() || to.isEmpty()) {
            System.out.println("Ошибка: названия вершин не могут быть пустыми!");
            return;
        }

        try {
            graph.addEdge(from, to, weight);
            System.out.println("Ребро '" + from + "' -> '" + to + "' с весом " + weight + " успешно добавлено!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void removeVertex() {
        System.out.print("Введите вершину для удаления: ");
        String vertex = scanner.nextLine().trim();

        if (vertex.isEmpty()) {
            System.out.println("Ошибка: название вершины не может быть пустым!");
            return;
        }

        try {
            graph.removeVertex(vertex);
            System.out.println("Вершина '" + vertex + "' успешно удалена!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void removeEdge() {
        System.out.print("Введите начальную вершину: ");
        String from = scanner.nextLine().trim();

        System.out.print("Введите конечную вершину: ");
        String to = scanner.nextLine().trim();

        if (from.isEmpty() || to.isEmpty()) {
            System.out.println("Ошибка: названия вершин не могут быть пустыми!");
            return;
        }

        try {
            graph.removeEdge(from, to);
            System.out.println("Ребро '" + from + "' -> '" + to + "' успешно удалено!");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void showAdjacent() {
        System.out.print("Введите вершину: ");
        String vertex = scanner.nextLine().trim();

        if (vertex.isEmpty()) {
            System.out.println("Ошибка: название вершины не может быть пустым!");
            return;
        }

        try {
            CustomList<String> adjacent = graph.getAdjacent(vertex);
            System.out.print("Смежные с '" + vertex + "': ");
            printList(adjacent);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void doDFS() {
        System.out.print("Введите стартовую вершину для DFS: ");
        String start = scanner.nextLine().trim();

        if (start.isEmpty()) {
            System.out.println("Ошибка: название вершины не может быть пустым!");
            return;
        }

        try {
            graph.dfs(start);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void doBFS() {
        System.out.print("Введите стартовую вершину для BFS: ");
        String start = scanner.nextLine().trim();

        if (start.isEmpty()) {
            System.out.println("Ошибка: название вершины не может быть пустым!");
            return;
        }

        try {
            graph.bfs(start);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void showGraphInfo() {
        System.out.println("=== ИНФОРМАЦИЯ О ГРАФЕ ===");
        System.out.println("Количество вершин: " + graph.getVertexCount());
        System.out.println("Количество рёбер: " + graph.getEdgeCount());
        System.out.println("========================");
    }


    private static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            }
        }
    }

    private static void printList(CustomList<?> list) {
        if (list.isEmpty()) {
            System.out.println("пусто");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i < list.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}