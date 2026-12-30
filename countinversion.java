public class countinversion {
    public static int merge(int arr[] , int s , int e , int mid){
        int n1 = mid-s + 1 ;
        int n2 = e-mid ;
        int L[] = new int[n1];
        int R[] = new int[n2];
        int k = s ; 
        int invCount = 0 ;
        for(int i = 0 ; i<n1 ; i++){
            L[i] = arr[k];
            k++;

        }
        k = mid +1 ;
        for(int j = 0 ; j<n2 ; j++){
            R[j]= arr[k];
            k++;
        }
        int i = 0 ; 
        int j = 0 ; 
        k = s ; 
        while(i<n1 && j<n2){
            if(L[i]<=R[j]){
                arr[k] = L[i];
                i++;
                k++;
            }
            else {
                arr[k]=R[j];
                j++ ; 
                k++ ;
                invCount += (n1-i); 

            }
           
            
        }
        while(i<n1){
                arr[k]= L[i];
                i++;
                k++;
            }
            while(j<n2){
                arr[k]= R[j];
                j++;
                k++;
            }
        return invCount ;
        

    }
    public static int mergesort(int arr[] , int s ,int e){
        if(s>=e){
            return 0 ; 
        }
        int mid = s + (e-s)/2 ;
        int leftcount = mergesort(arr, s, mid);
        int rightcount = mergesort(arr,mid+1,e);
        int intermediatecount = merge(arr,s,e,mid);
        int invCount = leftcount + rightcount + intermediatecount ;
        return invCount ;
    }
    public static int inverseCount(int arr[]){
        int s = 0 ; 
        int e = arr.length-1 ;
        int ans = mergesort(arr,s,e);
        return ans ;
    }
    public static void main(String[] args){
        int arr[] = {2,4,1,3,5};
        System.out.println(inverseCount(arr));
    }
    
}
