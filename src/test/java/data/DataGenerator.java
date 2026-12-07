package data;

import com.github.javafaker.Faker;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DataGenerator {
    private DataGenerator() {
    }

    private static final Faker faker = new Faker(new Locale("ru"));

    public static DeliveryInfo getDeliveryInfo() {
        Date futureDate = faker.date().future(10, TimeUnit.DAYS);
        String formattedDate = new SimpleDateFormat("dd.MM.yyyy").format(futureDate);

        return new DeliveryInfo(
                faker.address().cityName(),
                formattedDate,
                faker.name().fullName(),
                faker.phoneNumber().phoneNumber()
        );
    }

    public static String getNewDate() {
        Date futureDate = faker.date().future(20, TimeUnit.DAYS);
        return new SimpleDateFormat("dd.MM.yyyy").format(futureDate);
    }
}