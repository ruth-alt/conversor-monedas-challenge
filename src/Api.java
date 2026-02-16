package src;

import com.google.gson.Gson;
import io.github.cdimascio.dotenv.Dotenv;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

public class Api {
    private static final String URL = "https://v6.exchangerate-api.com/v6/";
    public static Optional<PairConversionResponse> getPairConversion(String pairOne, String pairTwo){
        Dotenv env = Dotenv.load();

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(Api.URL + env.get("API_KEY") + "/pair/" + pairOne.toUpperCase() + "/" + pairTwo.toUpperCase()))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Gson gson = new Gson();
            return Optional.ofNullable(gson.fromJson(response.body(), PairConversionResponse.class));
        } catch (Exception e){
            System.out.println("Error al obtener datos. " + e.getMessage());
            return Optional.empty();
        }
    }
}
