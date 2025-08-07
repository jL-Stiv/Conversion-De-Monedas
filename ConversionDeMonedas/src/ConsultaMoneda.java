import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {

    public Monedas buscaMoneda(String tipoDeMoneda){

        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/3377b20c4c95541b07ccf79e/latest/" + tipoDeMoneda + "/");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        //HttpResponse<String> response = null;
        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Monedas.class);

        } catch (Exception e) {
            throw new RuntimeException("NO encontre la Moneda!!");
        }
    }
}
