package Unit2;
import java.util.ArrayList;
import java.util.List;

public class ProductFilter {
    public static void main(String[] args) {
        List<Product> productList =new ArrayList<>();
        productList.add(new Product(1, "Lenovo", 56000));
        productList.add(new Product(2, "Lenovo", 98000));
        productList.add(new Product(3, "HP", 54800));
        productList.add(new Product(4, "Lenovo", 45000));
        productList.add(new Product(5, "Lenovo", 63000));
        productList.add(new Product(6, "HP", 145000));
//        List<Double> PriceList= productList.stream().
//                filter(p->p.price>70000).
//                map(p->p.price).
//                collect(Collectors.toList());
//        System.out.println(PriceList);

        //productList.stream().filter(product->product.price == 55000).forEach(product->System.out.println(product.name));
        long count = productList.stream().filter(product->product.price >= 55000).count();
        System.out.println(count);
    }
}
