package amazon;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class OutOfStockException extends RuntimeException{

    private String productId;
    private int availableQty;
    private int requestedQty;
}
