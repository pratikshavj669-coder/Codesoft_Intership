import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Currency selection
            System.out.print("Enter base currency (e.g., USD, INR, EUR): ");
            String baseCurrency = sc.next().toUpperCase();

            System.out.print("Enter target currency (e.g., USD, INR, EUR): ");
            String targetCurrency = sc.next().toUpperCase();

            // Amount input
            System.out.print("Enter amount to convert: ");
            double amount = sc.nextDouble();

            // API URL
            String urlStr = "https://api.exchangerate.host/convert?from="
                    + baseCurrency + "&to=" + targetCurrency + "&amount=" + amount;

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder response = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Extract converted amount (simple parsing)
            String resultText = response.toString();
            int index = resultText.indexOf("\"result\":");
            String converted =
                    resultText.substring(index + 9, resultText.indexOf("}", index));

            // Display result
            System.out.println("\n----- Conversion Result -----");
            System.out.println("Converted Amount: " + converted + " " + targetCurrency);

        } catch (Exception e) {
            System.out.println("❌ Error fetching exchange rate. Please try again.");
        }

        sc.close();
    }
}
