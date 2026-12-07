package data;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeliveryInfo {
    private String city;
    private String date;
    private String name;
    private String phone;
}