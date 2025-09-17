package sort;

public class BubleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
	        int arr[] = {6, 4, 5, 12, 2, 11, 9};    
	        bubbleSort(arr, arr.length);
	        display(arr);
	}
	
	public static void bubbleSort(int[] ar,int n) {
			
		if(n==1){
			return ;
		}
		 for (int i=0; i<n-1; i++) 
	        {
	            if(ar[i]>ar[i+1])
	            {
	            int temp =ar[i];
	            ar[i]=ar[i+1];
	            ar[i+1]=temp;
	            }
	            
	        } 
		 bubbleSort(ar,n-1);
		
		
	}
	
	public static void display(int arr[])                 //display the array
    {  
        for (int i=0; i<arr.length; ++i) 
        {
            System.out.print(arr[i]+" ");
        } 
    } 

}
