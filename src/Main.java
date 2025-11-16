import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelos.Coin;
import modelos.CoinAPI;
import modelos.ConversionRecord;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner read = new Scanner(System.in);
        String API = "4c963e17e548b3c83c40485a";
        Coin newCoin = null;

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        boolean running = true;

        String text = """
        ******************************************
        Sea bienvenido/a al Conversor de Moneda =]
        
        1) Dólar =>> Peso argentino
        2) Peso argentino =>> Dólar
        3) Dólar =>> Real brasileño
        4) Real brasileño =>> Dólar
        5) Dólar =>> Peso colombiano
        6) Peso colombiano =>> Dólar
        7) Salir
        Elija una opción válida:
        ******************************************
        """;

        while (running) {
            System.out.println(text);
            String pairs = "";

            var option = read.nextLine();

            try {
                switch (option) {
                    case "1":
                        pairs = "USD/ARS";
                        break;
                    case "2":
                        pairs = "ARS/USD";
                        break;
                    case "3":
                        pairs = "USD/BRL";
                        break;
                    case "4":
                        pairs = "BRL/USD";
                        break;
                    case "5":
                        pairs = "USD/COP";
                        break;
                    case "6":
                        pairs = "COP/USD";
                        break;
                    case "7": // exit the loop
                        running = false;
                        continue;
                    default:
                        if (Integer.parseInt(option) > 8) {
                            System.out.println("No se pudo encontrar esa opcion.");
                        }
                        continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un valor valido.");
                continue;
            }


            System.out.println("Ingrese el valor que desea convertir: ");
            String input = read.nextLine();
            int valueToConvert;

            try {
                valueToConvert = Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese solo numeros enteros validos.");
                continue;
            }

            String url = "https://v6.exchangerate-api.com/v6/"+API+"/pair/" + pairs;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            try {
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                String json = response.body();
                CoinAPI newCoinAPI = gson.fromJson(json, CoinAPI.class);

                if (newCoin == null) {
                    newCoin = new Coin(newCoinAPI);
                } else {
                    newCoin.setBaseCoin(newCoinAPI.base_code());
                    newCoin.setTargetCoin(newCoinAPI.target_code());
                    newCoin.setConversionRate(Double.parseDouble(newCoinAPI.conversion_rate()));
                }

                System.out.println(newCoin.convertTo(valueToConvert));
                System.out.println("Conversion history: ");

                for ( ConversionRecord c : newCoin.getConversions()) {
                    System.out.println(c);
                }

            } catch (Exception e) {
                System.out.println("Could not get response from API.");
                System.out.println(e.getMessage());
            }
        }
    }
}