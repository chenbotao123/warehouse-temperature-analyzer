package 第二天;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class EventAnalyzer {

    public static void main(String[] args)
            throws IOException {

        // 1. 读取文件
        Path path = Path.of("demo.csv");
        List<String> lines = Files.readAllLines(path);

        // 2. 保存所有 Event 对象
        ArrayList<Event> events = new ArrayList<>();

        // 3. 读取每一行 CSV
        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            String[] arr = line.split(",", -1);

            String eventId = arr[0];
            String sensorId = arr[1];
            int second = Integer.parseInt(arr[2]);
            int temp10 = Integer.parseInt(arr[3]);
            Event event = new Event(
                    eventId,
                    sensorId,
                    second,
                    temp10
            );

            events.add(event);
        }

        // 4. 全部事件按照 eventId 去重
        HashSet<String> allEventIds = new HashSet<>();

        int totalHotCount = 0;

        for (Event event : events) {

            boolean first =
                    allEventIds.add(event.getEventId());

            if (first && event.getTemp10() > 80) {
                totalHotCount++;
            }
        }   // 5. 按 sensorId 分组
        HashMap<String, ArrayList<Event>> groups =
                new HashMap<>();

        for (Event event : events) {

            String sensorId = event.getSensorId();

            if (!groups.containsKey(sensorId)) {
                groups.put(sensorId, new ArrayList<>());
            }

            groups.get(sensorId).add(event);
        }

        // 6. 分别处理每个传感器
        for (String sensorId : groups.keySet()) {

            ArrayList<Event> sensorEvents =
                    groups.get(sensorId);

            // 按 second 从小到大排序
            sensorEvents.sort(
                    Comparator.comparingInt(Event::getSecond)
            );

            // 当前传感器自己的去重集合
            HashSet<String> sensorEventIds =
                    new HashSet<>();

            ArrayList<Event> uniqueSensorEvents =
                    new ArrayList<>();
            int sensorHotCount = 0;

            System.out.println("传感器：" + sensorId);

            // 处理当前传感器的每一条事件
            for (Event event : sensorEvents) {

                boolean first =
                        sensorEventIds.add(
                                event.getEventId()
                        );

                if (!first) {
                    continue;
                }

                uniqueSensorEvents.add(event);

                if (event.getTemp10() > 80) {
                    sensorHotCount++;
                }

                System.out.println(
                        event.getEventId() + " " +
                                event.getSecond() + " " +
                                event.getTemp10()
                );
            }
            int alertCount =
                    countAlerts(uniqueSensorEvents);
            System.out.println("告警段数量：" + alertCount);

            System.out.println(
                    "原始事件数量：" +
                            sensorEvents.size()
            ); System.out.println(
                    "去重后事件数量：" +
                            sensorEventIds.size()
            );

            System.out.println(
                    "有效高温数量：" +
                            sensorHotCount
            );

            System.out.println();
        }

        // 7. 输出全部统计结果
        System.out.println("全部事件数量：" + events.size());
        System.out.println(
                "全部去重数量：" + allEventIds.size()
        );
        System.out.println(
                "全部重复数量：" +
                        (events.size() - allEventIds.size())
        );
        System.out.println(
                "全部有效高温数量：" + totalHotCount
        );
    }
    public static int countAlerts(
            ArrayList<Event> sensorEvents) {

        int currentRunCount = 0;
        int previousSecond = -1;
        int alertCount = 0; for (Event event : sensorEvents) {

            if (event.getTemp10() <=80) {
                currentRunCount = 0;
                continue;
            }

            if (currentRunCount == 0) {
                currentRunCount = 1;
            } else if  (event.getSecond() - previousSecond <= 120) {
                currentRunCount++;
            } else {
                currentRunCount = 1;
            }

            if (currentRunCount ==3 ) {
                alertCount++;
            }

            previousSecond = event.getSecond();
        }

        return alertCount;
    }
}
