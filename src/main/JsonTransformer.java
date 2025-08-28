package main;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;


public class JsonTransformer {

    public static void transform(Object o) {
        if (o instanceof JSONObject) {
            JSONObject jo = (JSONObject) o;
            List<String> keysToRemove = new ArrayList<>(jo.keySet()); // Получаем список ключей

            for (String key : keysToRemove) {
                Object value = jo.get(key);

                // Меняем имя поля на snake_case
                String newKey = toSnakeCase(key);

                // Если значение не является объектом/массивом, создаём новый объект с полем "value"
                if (!(value instanceof JSONObject || value instanceof JSONArray)) {
                    JSONObject wrapper = new JSONObject();
                    wrapper.put("value", value);
                    jo.remove(key); // Безопасно удаляем старый ключ
                    jo.put(newKey, wrapper); // Устанавливаем новый ключ
                } else {
                    // Продолжаем рекурсивную обработку
                    transform(value);
                    jo.remove(key); // Удаляем старый ключ
                    jo.put(newKey, value); // Новый ключ с обработанным значением
                }
            }
        } else if (o instanceof JSONArray) {
            JSONArray ja = (JSONArray) o;
            for (int i = 0; i < ja.length(); i++) {
                transform(ja.get(i));
            }
        }
    }

    /** * Преобразует camelCase в snake_case. */
    private static String toSnakeCase(String s) {
        return s.replaceAll("([A-Z]+)", "_$1").toLowerCase();
    }
}