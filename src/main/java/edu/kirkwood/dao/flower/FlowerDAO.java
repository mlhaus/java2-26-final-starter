package edu.kirkwood.dao.flower;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import edu.kirkwood.dao.GsonHelpers;
import edu.kirkwood.model.flower.FlowerData;
import edu.kirkwood.model.flower.TrefleFlowerResponse;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class FlowerDAO {

    private String apiURL;

    public FlowerDAO(String apiURL) {
        this.apiURL = apiURL;
    }

    public List<String> search(String commonName){
        // After completing part 1, change List<String> to List<FlowerData>
        // Then comment out the prettyPrintResponse line
        // Then replace the return statement with the one that calls the parse method.
        // Then uncomment the parse method.
        String responseBody = fetchRawData(commonName);
        GsonHelpers.prettyPrintResponse(responseBody);
        return Collections.emptyList();
//        return parse(responseBody);
    }

//    public static List<FlowerData> parse(String json) {
//        Gson gson = new GsonBuilder()
//                .registerTypeAdapter(LocalDate.class, new GsonHelpers.LocalDateDeserializer())
//                .create();
//
//        TrefleFlowerResponse flowerResponse = null;
//        try{
//            flowerResponse = gson.fromJson(json, TrefleFlowerResponse.class);
//        } catch (JsonSyntaxException e){
//            throw new RuntimeException(e);
//        }
//        return flowerResponse.getData();
//    }

    public String fetchRawData(String commonName){
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(apiURL + commonName)
                .get()
                .build();

        Response response  = null;
        try {
            response = client.newCall(request).execute();
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return null;
        }

        String responseBody = "";
        try{
            responseBody = response.body().string();
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return null;
        }
        return responseBody;
    }
}
