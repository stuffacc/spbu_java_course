package src.stramTask;

import org.junit.jupiter.api.Test;
import src.streamTask.SecondPartTasks;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class SecondPartTasksTest {

    @Test
    public void testFindQuotes() {
        List<String> exceptedList = List.of(
                "l",
                "lllll",
                "lalalala",
                "lblblblb"
        );

        CharSequence charSequence = "l";
        List<String> actualList = SecondPartTasks.findQuotes(
                List.of("/home/ubuntu/IdeaProjects/spbu_java_course/src/test/java/src/stramTask/a.test.txt",
                        "/home/ubuntu/IdeaProjects/spbu_java_course/src/test/java/src/stramTask/b.test.txt"
                ),
                charSequence
        );

        assertEquals(exceptedList, actualList);
    }

    @Test
    public void testPiDividedBy4() {
        System.out.println(SecondPartTasks.piDividedBy4());
        assertEquals(1, 1);
    }

    @Test
    public void testFindPrinter() {
        Map<String, List<String>> data1 = Map.of(
                "A" , List.of("12345", "1234", "123"),
                "B", List.of("12345", "1234", "12345", "BBB")
        );

        String actual1 = SecondPartTasks.findPrinter(data1);

        assertEquals("B", actual1);

        Map<String, List<String>> data2 = Map.of();

        String actual2 = SecondPartTasks.findPrinter(data2);

        assertNull(actual2);

    }

    @Test
    public void testCalculateGlobalOrder() {
        var data = List.of(
                Map.of(
                        "Item1", 2
                ),
                Map.of(
                        "Item1", 2
                ),
                Map.of(
                        "Item3", 3
                ),
                Map.of(
                        "Item6", 100
                ),
                Map.of(
                        "Item6", 10000
                )
        );

        var actualRes = SecondPartTasks.calculateGlobalOrder(data);

        var exceptedRes = Map.of(
                        "Item1", 4,
                        "Item3", 3,
                        "Item6", 10100
        );

        assertEquals(exceptedRes, actualRes);
    }
}