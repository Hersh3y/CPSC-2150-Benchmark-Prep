package edu.example.printshop.strategy;

import edu.example.printshop.util.PrintJob;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


//TODO: uncomment out this import statement
//import edu.example.printshop.strategy.strategies.*;

class QuoteCalculatorTest {

    //TODO: Once the pattern is complete, uncomment them and run the tests to see if they pass
     /*
     @Test
     void pickupStrategyPricesPickupDelivery() {
         PrintJob job = new PrintJob("P-1", "Matthew", 40, 3);

         Quote quote = new QuoteCalculator(new PickupStrategy())
                 .calculate(job, DeliveryMethod.PICKUP);

         assertEquals(1200, quote.printingCents());
         assertEquals(0, quote.deliveryCents());
         assertEquals(1200, quote.totalCents());
     }

     @Test
     void standardStrategyPricesStandardDelivery() {
         PrintJob job = new PrintJob("P-1", "Matthew", 40, 3);

         Quote quote = new QuoteCalculator(new StandardStrategy())
                 .calculate(job, DeliveryMethod.STANDARD);

         assertEquals(1200, quote.printingCents());
         assertEquals(500, quote.deliveryCents());
         assertEquals(1700, quote.totalCents());
     }

     @Test
     void rushStrategyPricesRushDelivery() {
         PrintJob job = new PrintJob("P-1", "Matthew", 40, 3);

         Quote quote = new QuoteCalculator(new RushStrategy())
                 .calculate(job, DeliveryMethod.RUSH);

         assertEquals(1200, quote.printingCents());
         assertEquals(1600, quote.deliveryCents());
         assertEquals(2800, quote.totalCents());
     }
     */


}
