package src;

import javax.swing.text.html.Option;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
import java.util.Scanner;

public class Menu {
    public static void showMenu (){

        boolean exit = false;
        Scanner scanner = new Scanner(System.in);

        while (!exit){
            System.out.println("""
                ****************** 👋 Bienvenido/a al Conversor de Monedas 🪙 ******************
                
                1) Dólar Estadounidense ==> Peso Argentino
                2) Peso Argentino ==> Dólar Estadounidense
                3) Dólar Estadounidense ==> Real Brasileño
                4) Real Brasileño ==> Dólar Estadounidense
                5) Won Coreano ==> Dólar Estadounidense
                6) Dólar Estadounidense ==> Won Coreano
                7) Salir
                
                Elija una opción válida:\s""");
            String optionSelected = scanner.nextLine();

            switch (optionSelected){
                case "1":{
                    Menu.executeOptionMenu("usd","ars");
                    break;
                }
                case "2":{
                    Menu.executeOptionMenu("ars","usd");
                    break;
                }
                case "3":{
                    Menu.executeOptionMenu("usd","brl");
                    break;
                }
                case "4":{
                    Menu.executeOptionMenu("brl","usd");
                    break;
                }
                case "5":{
                    Menu.executeOptionMenu("krw","usd");
                    break;
                }
                case "6":{
                    Menu.executeOptionMenu("usd","krw");
                    break;
                }
                case "7":{
                    exit = true;
                    break;
                }
                default: {
                    System.out.println("Opción inválida. Intente nuevamente.");
                    break;
                }
            }
        }
        System.out.println("👋 Bye Bye.");
    }

    private static void executeOptionMenu (String pairOne, String pairTwo){
        Scanner scanner = new Scanner(System.in);
        Optional<PairConversionResponse> res = Api.getPairConversion(pairOne,pairTwo);
        res.ifPresentOrElse(
                resp -> {
                    System.out.println("Ingrese el monto a convertir: ");
                    double inputValue = scanner.nextDouble();

                    LocalDateTime fechaLocal = LocalDateTime.ofInstant(
                            Instant.ofEpochSecond(resp.getTime_last_update_unix()),
                            ZoneId.systemDefault()
                    );

                    System.out.println("Última actualización: " + fechaLocal);
                    System.out.printf("Cotización: $ %.2f%n", 1 * resp.getConversion_rate());
                    System.out.printf("Conversión: $ %.2f%n", inputValue * resp.getConversion_rate());
                    scanner.nextLine();
                },
                () -> System.out.println("Servicio no disponible. Intente nuevamente más tarde.")
        );
    }
}
