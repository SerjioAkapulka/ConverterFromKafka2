package main;

import org.json.JSONObject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String jsonInput = """
                {"submitDate":"2025-08-01T00:00:00Z","prevAddress":{"postalCode":"613123"}}\s""";

        JSONObject obj = new JSONObject(jsonInput);
        JsonTransformer transformer = new JsonTransformer();
        JsonTransformer.transform(obj);
        System.out.println(obj.toString(2)); // Красивое отображение результата
    }
}
