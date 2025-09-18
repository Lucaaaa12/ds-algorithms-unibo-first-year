package algorithm.sorting;

/**
 * This class contains various sorting algorithms
 */
public class Sorting {


    //----------------------------SELECTIONSORT WITH T---------------------------------
    /**
     * Sorts the specified array according to the ordering induced by the compareTo() method in &Theta;(n<sup>2</sup>)
     * <p>
     * Implements the selectionsort algorithm.
     * <ul>
     * <li> Worst/Average/Best-case cost: &Theta;(n<sup>2</sup>)
     * </ul>
     * @param A the array to be sorted
     * @param <T> class of the object in the array
     */
    public static <T extends Comparable<T>> void selectionsort(T A[]) {
        for(int i=0;i<A.length-1;i++){
            int m=i;
            for(int j=i+1;j<A.length;j++){
                if(A[j].compareTo(A[m]) < 0) m=j;  
            }
            if(m!=i) swap(A,i,m);
        }
    }

    private static <T extends Comparable <T>> void swap(T A[], int i, int j){
        T temp = A[i];
        A[i]=A[j];
        A[j]=temp;
    }

    //----------------------------SELECTIONSORT WITH INT---------------------------------
    /**
     * Sorts the specified array into ascending numerical order in &Theta;(n<sup>2</sup>)
     * <p>
     * Implements the selectionsort algorithm.
     * <ul>
     * <li> Worst/Average/Best-case cost: &Theta;(n<sup>2</sup>)
     * </ul>
     * @param A the array to be sorted
     */
    
    
     public static void selectionsort(int A[]) {
        for(int i=0;i<A.length-1;i++){
            int m=i;
            for(int j=i+1;j<A.length;j++){
                if(A[j]<A[m]) m=j;
            }
            if(m!=i) swap(A,i,m);
        }
    }

    private static void swap(int A[], int i, int j){
        int temp=A[i];
        A[i]=A[j];
        A[j]=temp;
    } 
    //----------------------------INSERTIONSORT WITH T---------------------------------
    /**
     * Sorts the specified array according to the ordering induced by the compareTo() method in O(n<sup>2</sup>)
     * <p>
     * Implements the insertionsort algorithm.
     * <ul>
     * <li> Worst/Average-case cost: &Theta;(n<sup>2</sup>)
     * <li> Best-case cost: &Theta;(n)
     * </ul>
     * @param A the array to be sorted
     * @param <T> class of the object in the array
     */
    public static <T extends Comparable<T>> void insertionsort(T A[]) {
        for(int i=1; i<A.length;i++){
            int j=i;
            while(j>0 && A[j].compareTo(A[j-1])<0){
                swap(A,j,j-1);
                j--;
            }
        }
    
    }
    //----------------------------INSERTIONSORT WITH INT---------------------------------
    /**
     * Sorts the specified array into ascending numerical order in O(n<sup>2</sup>)
     * <p>
     * Implements the insertionsort algorithm.
     * <ul>
     * <li> Worst/Average-case cost: &Theta;(n<sup>2</sup>)
     * <li> Best-case cost: &Theta;(n)
     * </ul>
     * @param A the array to be sorted
     */
    public static void insertionsort(int A[]) {
        for(int i=1; i<A.length;i++){
            int j=i;
            while(j>0 && A[j]<A[j-1]){
                swap(A,j,j-1);
                j--;
            }
        }
    }



    //----------------------------MERGESORT WITH T---------------------------------
    /**
     * Sorts the specified array according to the ordering induced by the compareTo() method in &Theta;(nlogn)
     * <P>
     * Implements the mergesort algorithm.
     * <ul>
     * <li> Worst/Average/Best-case cost: &Theta;(nlogn)
     * </ul>
     * @param A the array to be sorted
     * @param <T> class of the object in the array
     */
    public static <T extends Comparable<T>> void mergesort(T A[]) {
        mergesortPARAM(A,0,A.length-1);
    }

    private static <T extends Comparable<T>> void mergesortPARAM(T A[], int p, int r){
        if(p<r){
            int q = p + (r - p)/2; // riscrittura di (p+r)/2 per evitare overflow con p,r grandi
            mergesortPARAM(A,p,q);
            mergesortPARAM(A,q+1,r);
            merge(A,p,q,r);
        }
    }
    
    private static <T extends Comparable<T>> void merge(T A[], int p, int q, int r){
        @SuppressWarnings("unchecked")  
        T[] B = (T[]) new Comparable[r - p + 1];   //int[] B = new int[r-p+1];
    
        int i=p;
        int j=q+1;
        int k=0;//indice inizio di B
        while(i<=q && j<=r){    // Condition A[i] <= A[j] makes the algorithm stable
            if (A[i].compareTo(A[j])<=0){
                 B[k]=A[i];
                 i++;
            }
            else{
                B[k]=A[j];
                j++;
            }
            k++;
        }
        //If i <= q append A[i, ... , q] to B[1, ... , k - 1]
        while(i<=q){
            B[k]=A[i];
            k++;
            i++;
        }
        //If j <= r append A[j, ... , r] to B[1, ... , k - 1]
        while(j<=r){
            B[k]=A[j];
            k++;
            j++;
        }
        //Copy the sorted numbers from B[1, ... ,r - p + 1] to A[p, ... ,r]
        for(k=0;k<B.length;k++){
            A[p+k]=B[k];
        }

    }

    //-----------------------------MERGESORT WITH INT--------------------------------------
    /**
     * Sorts the specified array into ascending numerical order in &Theta;(nlogn)
     * <p>
     * Implements the mergesort algorithm.
     * <ul>
     * <li> Worst/Average/Best-case cost: &Theta;(nlogn)
     * </ul>
     * @param A the array to be sorted
     */
    public static void mergesort(int A[]) {
        mergesortPARAM(A,0,A.length-1);
    }
    
    private static void mergesortPARAM(int A[], int p, int r){
        if(p<r){
            int q = p + (r - p)/2; // riscrittura di (p+r)/2 per evitare overflow con p,r grandi
            mergesortPARAM(A,p,q);
            mergesortPARAM(A,q+1,r);
            merge(A,p,q,r);
        }
    }

    private static void merge(int A[], int p, int q, int r){
        int[] B = new int[r-p+1];
        int i=p;
        int j=q+1;
        int k=0;//indice inizio di B
        while(i<=q && j<=r){    // Condition A[i] <= A[j] makes the algorithm stable
            if (A[i]<=A[j]){
                 B[k]=A[i];
                 i++;
            }
            else{
                B[k]=A[j];
                j++;
            }
            k++;
        }
        //If i <= q append A[i, ... , q] to B[1, ... , k - 1]
        while(i<=q){
            B[k]=A[i];
            k++;
            i++;
        }
        //If j <= r append A[j, ... , r] to B[1, ... , k - 1]
        while(j<=r){
            B[k]=A[j];
            k++;
            j++;
        }
        //Copy the sorted numbers from B[1, ... ,r - p + 1] to A[p, ... ,r]
        for(k=0;k<B.length;k++){
            A[p+k]=B[k];
        }

    }
    //-----------------------------QUICKSORT WITH T--------------------------------------
    /**
     * Sorts the specified array according to the ordering induced by the compareTo() method in O(n<sup>2</sup>) and O(nlogn) on the average
     * <p>
     * Implements the quicksort algorithm.
     * <ul>
     * <li> Worst-case cost:  &Theta;(n<sup>2</sup>)
     * <li> Average/Best-case cost: &Theta;(nlogn)
     * </ul>
     * @param A the array to be sorted
     * @param <T> class of the object in the array
     */

     public static <T extends Comparable<T>> void quicksort(T A[]) {
        quicksortPARAM(A, 0, A.length-1);
    }

    private static <T extends Comparable<T>> void quicksortPARAM(T A[], int p, int r){
        if(p<r){
            int q=partition(A,p,r);
            //Here ∀i ≤ q − 1, A[i] ≤ A[q] and ∀i ≥ q + 1, A[i] > A[q]
            quicksortPARAM(A,p,q-1);
            quicksortPARAM(A,q+1,r);
        }
    }

    
    private static <T extends Comparable<T>> int partition(T A[], int p, int r){
        T x=A[r];
        int i=p-1;
        for(int j=p; j<=r-1;j++){
            if(A[j].compareTo(x)<=0){
                swap(A,i+1,j);
                i++;
            }
        }
        swap(A,i+1,r);
        return (i+1);
    }

    //-----------------------------QUICKSORT WITH INT--------------------------------------

    /**
     * Sorts the specified array into ascending numerical order in O(n<sup>2</sup>) and O(nlogn) on the average
     * <p>
     * Implements the quicksort algorithm.
     * <ul>
     * <li> Worst-case cost:  &Theta;(n<sup>2</sup>)
     * <li> Average/Best-case cost: &Theta;(nlogn)
     * </ul>
     * @param A the array to be sorted
     */
    public static void quicksort(int A[]) {
        quicksortPARAM(A, 0, A.length-1);
    }

    private static void quicksortPARAM(int A[], int p, int r){
        if(p<r){
            int q=partition(A,p,r);
            //Here ∀i ≤ q − 1, A[i] ≤ A[q] and ∀i ≥ q + 1, A[i] > A[q]
            quicksortPARAM(A,p,q-1);
            quicksortPARAM(A,q+1,r);
        }
    }

    private static int partition(int A[], int p, int r){
        int x=A[r];
        int i=p-1;
        for(int j=p; j<=r-1;j++){
            if(A[j]<=x){
                swap(A,i+1,j);
                i++;
            }
        }
        swap(A,i+1,r);
        return (i+1);
    }


//-----------------------------COUNTINGSORT WITH INT--------------------------------------

    /**
     * Sorts the specified array into ascending numerical order in &Theta;(n+k)
     * <p>
     * Implements the countingsort algrithm.
     * <ul>
     * <li> Worst/Average/Best-case cost: &Theta;(n+k), where k = max(<code>A</code>)-min(<code>A</code>)+1
     * </ul>
     * @param A the array to be sorted
     */
    public static void countingsort(int A[]) {
        if(A.length==0) return;

        int a=A[0];//min(A)
        int b=A[0];//max(A)
        //find max and min
        for(int i=0;i<A.length;i++){
            if(A[i]<a) a=A[i];
            if(A[i]>b) b=A[i];
        }
        int k=b-a+1;
        int[] B = new int[k];
        for(int i=0; i<k;i++) B[i]=0;
        //count
        for(int i=0;i<A.length;i++){
            B[ A[i]-a ]=B[ A[i]-a ] +1;
        }
        //re-arrange
        int j=0;
        for(int i=0; i<k;i++){
            while(B[i]>0){
                A[j]=i+a;
                B[i]--;
                j++;
            }
        }
    }


    /**
	* Sorts the specified array according to the ordering induced by the compareTo() method in O(n log n)
	* using the heapsort algorithm.
	* <ul>
	* <li> Worst-case: &Theta;(n log n)
	* <li> Best-case: &Theta;(n)		
	* </ul>
	* @param A the array to be sorted
	* @param <T> class of the object in the array
	*/
	public static <T extends Comparable<T>> void heapsort(T A[]) {
		heapify(A, A.length - 1, 0);
		for (int c = (A.length - 1); c > 0; c--) {
			T k = findmax(A);
			deletemax(A, c);
			A[c] = k;
		}
	}
	
	/**
	* Transforms the array A with n elements in an arrayheap.
	* It proceeds recursively by fist creating sub arrayheaps rooted at index i
	*/	
	private static <T extends Comparable<T>> void heapify(T A[], int n, int i) {
		if (i >= n) return;
		heapify(A, n, left(i));
		heapify(A, n, right(i));
		fixheap(A, n, i);
	}
	
	/**
	* Returns the index of the left son
	*/	
	private static int left(int i) {
		return ( 2*i + 1 );
	}

	/**
	* Returns the index of the right son
	*/	
	private static int right(int i) {
		return ( 2*i + 2 );
	}
		
	/**
	* Fix the sub arrayheap rooted at position i of a the arrayheap A of length c, 
	* assuming only the root can be ill-placed
	*/		
	private static <T extends Comparable<T>> void fixheap(T A[], int c, int i) {
		int l = left(i), r = right(i);
		if (l > c) return;
		int max = l;
		if (r <= c && A[l].compareTo(A[r]) < 0)
			max = r;
		if (A[i].compareTo(A[max]) < 0) {
			swap(A, i, max);
			fixheap(A, c, max);
		}
	}
	
	/**
	* Returns the maximal element from an arrayheap A
	*/	
	private static <T> T findmax(T A[]) {
		return A[0];
	}

	/**
	* Removes the maximal element in an arrayheap A of length c
	*/		
	private static <T extends Comparable<T>> void deletemax(T A[], int c) {
		if (c <= 0) return;
		A[0] = A[c];
		c--;
		fixheap(A, c, 0);
	}	

	/**
	* Swaps the two elements in positions i and j in the array A
	*/		
	private static <T> void swap(T A[], int i, int j) {
		T tmp = A[i];
		A[i] = A[j];
		A[j] = tmp;
	}	
                        
}


