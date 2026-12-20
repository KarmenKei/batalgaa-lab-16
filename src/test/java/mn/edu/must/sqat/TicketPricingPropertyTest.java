package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TicketPricingPropertyTest {
    @Test
    void groupDiscountPreservesFreeTicketsAndReducesPaidFares() {
        TicketPricing pricing = new TicketPricing();
        Random random = new Random(16);
        for (int i = 0; i < 2_000; i++) {
            int age = random.nextInt(121);
            boolean weekend = random.nextBoolean();
            int smallGroup = 1 + random.nextInt(9);
            int largeGroup = 10 + random.nextInt(Integer.MAX_VALUE - 9);
            int regular = pricing.finalPrice(age, weekend, smallGroup);
            int discounted = pricing.finalPrice(age, weekend, largeGroup);
            String context = "age=" + age + ", weekend=" + weekend
                    + ", group " + smallGroup + " pays " + regular
                    + ", group " + largeGroup + " pays " + discounted;
            assertTrue(discounted >= 0, context);
            assertTrue(regular == 0 ? discounted == 0 : discounted < regular, context);
        }
    }
}
