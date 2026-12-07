/**
Write a description of class ArrayDriver here.
 *
@author (your name)
@version (a version number or a date)
 */
public class ArrayDriver
{
    public static void main(String[] args){
        //create an array with an initializer list
        int[] scores = {88,62,12,93,99,2,1,19};
        
        
        // create an array with default values
        int[] emptySlots = new int[5];
        
        ArrayToolBox.curveScores(scores,5);
        //ArrayToolBox.selectionSort(scores); 
        ArrayToolBox.insertionSort(scores); 
        ArrayToolBox.printArray(scores);
        System.out.println();
        ArrayToolBox.printArray(emptySlots);
        // aray index out of bound   exception without -1
        // System.out.println(scores[scores.length]);
        
        
        
        
    }
}