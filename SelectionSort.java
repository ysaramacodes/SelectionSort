package Arrayhw1;

//import java.util.Arrays;

public class SelectionSort {

	//public static void main(String[] args) {
	public void sort(Integer[] arrayToSort){
		Integer temp=0;
		 int min=arrayToSort[0];
		 	for(int i=0; i < arrayToSort.length-1; i++) {
		 		min=i;
		       for(int j=i+1; j <arrayToSort.length;j++) {
		    	 
		    	 if(arrayToSort[j]<arrayToSort[min]) {
		    		 min=j;
		    	 }
	            
	   
	        }
		       temp=arrayToSort[i];
		       arrayToSort[i]=arrayToSort[min];
		       arrayToSort[min]=temp;
		       //System.out.println(Arrays.toString(a));
		 }
        }

}
