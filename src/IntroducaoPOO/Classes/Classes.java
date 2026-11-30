package IntroducaoPOO.Classes;

import IntroducaoPOO.Test.Product;

public class Classes {
    public static void main(String[] args) {
        Product casasBahia = new Product();
        casasBahia.setName("TV");
        casasBahia.setPrice(900.00);
        casasBahia.setQuantity(10);
        System.out.println(casasBahia.getName());
        System.out.println(casasBahia.getPrice());
        System.out.println(casasBahia.getQuantity());
        System.out.println(casasBahia.totalValueInStock());
        casasBahia.AddProducts(5);
        System.out.println(casasBahia.getQuantity());
        System.out.println(casasBahia.totalValueInStock());
        casasBahia.RemoveProducts(5);
        System.out.println(casasBahia.getQuantity());
        System.out.println(casasBahia.totalValueInStock());

    }
}
