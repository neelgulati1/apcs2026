/**
Write a description of class ArrayToolBox here.
 *
@author (your name)
@version (a version number or a date)
 */
public class ArrayToolBox
{
    // Helper method to display array contents
    
    public static void printArray(int[] arr){
        System.out.print("[");
        for (int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
            if (i<arr.length-1)
            System.out.print(", ");
        }
        System.out.print("]");
        
    }
    
    // add bonus to every element of grades, cappping any scores at 100
    public static void curveScores(int[] grades, int bonus){
        for (int i = 0; i<grades.length; i++){
            if (grades[i]<(100-bonus)){
                grades[i]+=bonus;
            }
            else
            grades[i]=100;
        }
    }
    
    
    // work on any array 
    //  worst case - O(n) time. Inspect all elements
    public static int linearSearch(int [] arr, int target){
        for (int i =0; i<arr.length; i++){
            if (arr[i] == target){
                return i; // exits method when return reached
            }
        }
        
        return -1; // target not found
    }
    
    // precondition; arr must be sorted in ascending order
    public static int binarySearch(int[] arr, int target){
        int low = 0;
        int high = arr.length-1;
        
        while (low<=high){
            int middle = (low+high)/2;
            
            if (arr[middle] == target){
                return middle;
            }
            else if (target<arr[middle])
            high = middle -1; // eliminate upper
            else if (target>arr[middle])
            low=middle+1;
        }
        return -1;
    }
    
    // selection sort runs in quadratic time 0(n^2)
    // at most, it performs n-1 swaps
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            
            // find the index of the smallest element in the unsorted region
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex])
                minIndex = j;
            }
            
            // swap the found minimum into position i
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[temp] = arr[i]; 
            
        }
    }
    //best case = linear time 0(n)
    // worst case = quadratic time 0(n&2)
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // shift elements greater than key to the right
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            
            arr[j+i] = key;
        }
    }
}