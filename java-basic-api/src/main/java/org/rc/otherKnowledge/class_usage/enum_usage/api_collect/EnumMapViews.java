package org.rc.otherKnowledge.class_usage.enum_usage.api_collect;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

/**
 * 知识点：EnumMap 的视图（keySet / values / entrySet）与 remove/clear。
 *
 * EnumMap 的 keySet 迭代顺序固定为枚举声明顺序（ordinal）；
 * values()/entrySet() 视图与 keySet 保持同步，对视图的修改会反映到原 Map。
 */
public class EnumMapViews {

    enum TrafficLight {
        RED, YELLOW, GREEN
    }

    public static void main(String[] args) {
        EnumMap<TrafficLight, String> map = new EnumMap<>(TrafficLight.class);
        map.put(TrafficLight.RED, "停");
        map.put(TrafficLight.GREEN, "行");
        map.put(TrafficLight.YELLOW, "等");

        Set<TrafficLight> keys = map.keySet();
        System.out.println("keySet（声明顺序）: " + keys); // [RED, YELLOW, GREEN]

        System.out.println("values : " + map.values()); // [停, 等, 行]（按 key 顺序）
        System.out.println("entrySet : " + map.entrySet());

        // 通过视图删除
        keys.remove(TrafficLight.YELLOW);
        System.out.println("删除 YELLOW 后 : " + map);

        System.out.println("containsKey RED : " + map.containsKey(TrafficLight.RED)); // true
        System.out.println("containsValue 行 : " + map.containsValue("行")); // true

        map.remove(TrafficLight.RED);
        map.clear();
        System.out.println("clear 后 size : " + map.size()); // 0

        // 允许 null value
        map.put(TrafficLight.GREEN, null);
        System.out.println("null value : " + map.containsKey(TrafficLight.GREEN)); // true
    }
}


/*
 * ===== 运行结果 =====
 * keySet（声明顺序）: [RED, YELLOW, GREEN]
 * values : [停, 等, 行]
 * entrySet : [RED=停, YELLOW=等, GREEN=行]
 * 删除 YELLOW 后 : {RED=停, GREEN=行}
 * containsKey RED : true
 * containsValue 行 : true
 * clear 后 size : 0
 * null value : true
 */
