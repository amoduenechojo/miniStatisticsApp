public class StatisticsApp{

        public static double calculateSumOfMean(double [] numbers){  
            double sum = 0; 
            double sumOfMean = 0;
            double subtractionOfMean = 0;
            double squareOfDifference = 0;
            double additionOfDifference = 0;



            for(int count = 0; count < numbers.length; count++){
                 sum = sum + count;      
           }
        
             sumOfMean = sum/numbers.length;

        
             for(int index = 0; index < numbers.length; index++){
                subtractionOfMean -= sumOfMean;

           
                squareOfDifference = subtractionOfMean * subtractionOfMean;

            
                additionOfDifference += squareOfDifference;
            }


            double divisorOfAddition = 0;
                divisorOfAddition = additionOfDifference / numbers.length;
            
     return divisorOfAddition;
        }

}
