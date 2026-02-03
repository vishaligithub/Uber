package amazon;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
public class Product {

    private String id;
    private String name;
    private double price;
    private ProductCategory category;
    private String brand;
    private String color;

    public Product(Builder builder){
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
        this.category = builder.category;
        this.brand = builder.brand;
        this.color = builder.color;
    }

    public static class Builder {

        private final String id;
        private final String name;
        private final double price;

        private ProductCategory category;
        private String brand;
        private String color;


        public Builder(String id, String name, double price){
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public Builder category(ProductCategory category){
            this.category = category;
            return this;
        }

        public Builder brand(String brand){
            this.brand = brand;
            return this;
        }

        public Builder color(String color){
            this.color = color;
            return this;
        }

        public Product build(){
            return new Product(this);
        }

    }
}
