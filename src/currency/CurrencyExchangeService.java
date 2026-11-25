package currency;

import java.util.Map;

public class CurrencyExchangeService {

    // Kurzy vyjadřují hodnotu jedné jednotky měny v CZK.
    private final Map<Currency, Double> exchangeRates = Map.of(
            Currency.CZK, 1.0,
            Currency.EUR, 25.0,
            Currency.USD, 23.0,
            Currency.GBP, 29.0
    );

    public double convert(double amount, Currency from, Currency to) {

        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid amount.");
        }

        if (from == null || to == null) {
            throw new IllegalArgumentException("Currency cannot be null.");
        }

        // Pokud jsou měny stejné, není potřeba nic přepočítávat.
        if (from == to) {
            return amount;
        }

        // Převod původní částky na CZK.
        double amountInCZK = amount * exchangeRates.get(from);

        // Převod CZK na cílovou měnu.
        return amountInCZK / exchangeRates.get(to);
    }
}