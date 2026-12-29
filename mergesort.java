public class mergesort{
    public static void merge(int arr[], int s , int e , int mid){
        int n1 = mid - s + 1 ;
        int n2 = e-mid ;
        int L[] = new int[n1];
        int R[] = new int[n2];
        int k = s ;
        for(int i = 0;i<n1;i++){
            L[i] = arr[k];
            k++ ;
        }
        k = mid +1 ;
        for(int j=0 ; j<n2 ; j++){
            R[j]= arr[k];
            k++ ;
        }
        int i = 0 ;
        int j = 0 ;
        k = s ;
        while(i<n1 && j<n2){
            if(L[i]<=R[j]){
                arr[k] = L[i];
                i++;
                k++ ;
            }
            else {
                arr[k] = R[j];
                j++;
                k++;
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

    }
    public static void sort(int arr[] , int l , int r){
        int s = l ;
        int e = r ;
        while(s>=e){
            return ;
        }
        int mid = (s+e)/2 ;
        sort(arr,s,mid);
        sort(arr,mid+1,e);
        merge(arr,s,e,mid);
    }
    public static void main(String args[]){
        int arr[] = {20,50,60,40,10,40,70};

        sort(arr,0,arr.length-1);
        for(int i = 0 ; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}