package CandyStorage;

import lombok.Data;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class CandyBoxesStore {
    public static void main(String[] args) {
        Candy candy1 = new Candy("Мишка на севере", "Первая кондитерская фабрика", 28, 4, Set.of("Мишка косолапый", "Мишка"));
        Candy candy2 = new Candy("Мишка в лесу", "Триумф", 32, 2, Set.of("Мишка косолапый"));
        Candy candy3 = new Candy("Трюфель", "Триумф", 44, 5, Set.of("Трюфель классический", "Трюфель шоколадный"));
        Candy candy4 = new Candy("Победа", "Первая кондитерская фабрика", 14, 12, Set.of("ПОБЕДА"));

        List<Candy> candies = List.of(candy1, candy2, candy3, candy4);

        List<Candy> candiesForBox =
                candies.stream()
                        .filter(c -> CandyBox.isProducerAllowed(c))
                        .map(candy -> new Candy(candy.getName(), candy.getProducer(), candy.getPrice(), candy.getAmountSold(), candy.getAlternateNames()))
                        .sorted(Comparator.comparing(Candy::getName))
                        .toList();

        CandyBox candyBox = new CandyBox("С Новым Годом", candiesForBox, candiesForBox.size());

        candyBox.printContent();
    }
}

