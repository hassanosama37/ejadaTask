import org.json.*;
import java.nio.file.*;
import java.util.*;

public class Main {

    static JSONObject convertXmlToJson(String path) throws Exception
    {
        String xml = new String(Files.readAllBytes(Paths.get(path)));
        return XML.toJSONObject(xml);
    }

    static String search(Object data, String key)
    {
        ArrayList<Object> list = new ArrayList<>();
        list.add(data);

        for (int i = 0; i < list.size(); i++)
        {
            Object item = list.get(i);
            if (item instanceof JSONObject)
            {
                JSONObject object = (JSONObject) item;
                if (object.has(key))
                    return object.get(key).toString();
                if (object.has("Name") && object.get("Name").toString().equals(key))
                    return object.get("Value").toString();

                for (String name : object.keySet())
                {
                    list.add(object.get(name));
                }
            }

            if (item instanceof JSONArray)
            {
                JSONArray array = (JSONArray) item;
                for (int j = 0; j < array.length(); j++)
                {
                    list.add(array.get(j));
                }
            }
        }

        return "Not found";
    }

    public static void main(String[] args) throws Exception
    {
        JSONObject json = convertXmlToJson("src/main/resources/XMLResponseData.xml");
        Scanner input = new Scanner(System.in);
        String answer;

        do {
            System.out.print("Enter attribute name: ");
            String key = input.nextLine().trim();
            System.out.println("Value = " + search(json, key));
            System.out.print("Search again? (Y/N): ");
            answer = input.nextLine().trim();
        } while (!answer.equalsIgnoreCase("N"));
    }
}
