package CandyStorage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Data
public class Candy {
    //название
    final String name;
    //производитель
     String producer;
    //цена
    final double price;
    //проданное количество
    final int amountSold;
    //другие варианты названия
    final Set<String> alternateNames;

        public Candy(String name, String producer, double price, int amountSold, Collection<String> alternateNames) {
        this.name = name;
       this.producer = producer;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = Set.copyOf(alternateNames);
    }
    public Candy(String name, double price, int amountSold, Collection<String> alternativeNames) {
        this.name = name;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = Set.copyOf(alternativeNames);
    }

    public Candy(String name, double price, int amountSold) {
        this.name = name;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = new HashSet<>();
    }

}

