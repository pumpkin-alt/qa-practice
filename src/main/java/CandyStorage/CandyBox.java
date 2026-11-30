package CandyStorage;

import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class CandyBox {
    final String boxTitle;
    final List<Candy> candies;
    final long numberOfCandies;

    private static final List<String> prohibitedProducers = List.of("Триумф");

    public static boolean isProducerAllowed(Candy candy) {
        return prohibitedProducers.stream()
                .noneMatch(producer -> producer.equals(candy.getProducer()));
    }

    public void printContent() {
        System.out.println("Набор " + boxTitle + ", содержит " + numberOfCandies + " конфет");
        candies.forEach(candy -> System.out.println(candy.name + " производства " + candy.producer + ", цена: " + candy.price));
    }
}