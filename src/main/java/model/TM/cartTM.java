package model.TM;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class cartTM {
    private String itemCode;
    private String description;
    private int qty;
    private Double unitPrice;
    private Double total;


}
