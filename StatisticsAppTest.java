import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class StatisticsAppTest{

    @Test
    public void testCalculateSumOfMean(){
        
        double [] numbers = {2, 6, 8, 5};
        StatisticsApp statistic = new StatisticsApp();
        double expectedLength = 16.875;

        double actualLength = statistic.calculateSumOfMean(numbers);
        assertEquals(expectedLength, actualLength);
    }
}
