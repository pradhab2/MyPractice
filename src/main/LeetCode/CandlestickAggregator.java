package LeetCode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CandlestickAggregator {

    /**
     * Represents a single price and timestamp from the input stream.
     */
    public static class PriceDataPoint {
        final int price;
        final long timestamp;

        public PriceDataPoint(int price, long timestamp) {
            this.price = price;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return "PriceDataPoint{price=" + price + ", timestamp=" + timestamp + '}';
        }
    }

    /**
     * Represents the aggregated historical data for a fixed time interval (a candlestick).
     */
    public static class Candlestick {
        final long startTime;
        int firstPrice;
        int lastPrice;
        int maxPrice;
        int minPrice;

        public Candlestick(long startTime, int price) {
            this.startTime = startTime;
            this.firstPrice = price;
            this.lastPrice = price;
            this.maxPrice = price;
            this.minPrice = price;
        }

        public void update(int price) {
            this.lastPrice = price;
            this.maxPrice = Math.max(this.maxPrice, price);
            this.minPrice = Math.min(this.minPrice, price);
        }

        @Override
        public String toString() {
            return "Candlestick{" +
                    "startTime=" + startTime +
                    ", firstPrice=" + firstPrice +
                    ", lastPrice=" + lastPrice +
                    ", maxPrice=" + maxPrice +
                    ", minPrice=" + minPrice +
                    '}';
        }
    }

    /**
     * Step 1: Parses the comma-separated input string into a list of PriceDataPoint objects.
     * Assumes input is sorted by timestamp and values are non-negative integers.
     *
     * @param input The input string in "price:timestamp,..." format.
     * @return A list of parsed PriceDataPoint objects.
     */
    public static List<PriceDataPoint> parsePrices(String input) {
        List<PriceDataPoint> pricePoints = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            return pricePoints;
        }

        String[] pairs = input.split(",");
        for (String pair : pairs) {
            String[] parts = pair.split(":");
            if (parts.length == 2) {
                try {
                    int price = Integer.parseInt(parts[0].trim());
                    long timestamp = Long.parseLong(parts[1].trim());
                    pricePoints.add(new PriceDataPoint(price, timestamp));
                } catch (NumberFormatException e) {
                    System.err.println("Error parsing number in pair: " + pair);
                }
            }
        }
        return pricePoints;
    }

    /**
     * Step 2: Aggregates a list of PriceDataPoint objects into a list of Candlestick objects
     * based on a fixed interval duration.
     *
     * @param prices The list of price data points (assumed sorted by timestamp).
     * @param intervalDuration The duration of each aggregation interval (e.g., 10).
     * @return A list of aggregated Candlestick objects.
     */
    public static List<Candlestick> aggregateCandlesticks(List<PriceDataPoint> prices, long intervalDuration) {
        List<Candlestick> candlesticks = new ArrayList<>();
        if (prices == null || prices.isEmpty()) {
            return candlesticks;
        }

        Candlestick currentCandle = null;

        for (PriceDataPoint point : prices) {
            long currentIntervalStartTime = (point.timestamp / intervalDuration) * intervalDuration;

            if (currentCandle == null || currentCandle.startTime != currentIntervalStartTime) {
                // Start a new candlestick for a new interval
                currentCandle = new Candlestick(currentIntervalStartTime, point.price);
                candlesticks.add(currentCandle);
            } else {
                // Update the existing candlestick in the current interval
                currentCandle.update(point.price);
            }
        }

        return candlesticks;
    }

    // Main method to run the example
    public static void main(String[] args) {
        String input = "1:0,3:10,2:12,4:19,5:35";
        long interval = 10;

        System.out.println("Input Prices: " + input);
        System.out.println("Aggregation Interval: " + interval);

        List<PriceDataPoint> pricePoints = parsePrices(input);
        System.out.println("\nParsed Price Points:");
        for (PriceDataPoint pp : pricePoints) {
            System.out.println(pp);
        }

        List<Candlestick> candlesticks = aggregateCandlesticks(pricePoints, interval);
        System.out.println("\nAggregated Candlesticks:");
        for (Candlestick candle : candlesticks) {
            System.out.println(candle);
        }
    }
}

