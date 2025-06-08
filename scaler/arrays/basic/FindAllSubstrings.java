package scaler.arrays.basic;

/**
 * Q1) Find all substrings in a String
 *
 */
public class FindAllSubstrings {

    public void generateAllSubStrings(int [] arr){

/**
 * BRUTE FORCE APPROACH
 */
        for(int i =0 ; i < arr.length;i++){
            int startIndex = i;
            int endIndex = i;
            for (int j = startIndex; j < arr.length;j++){
                System.out.print("[");
                for (int k = startIndex; k <=endIndex; k++){
                    System.out.print(arr[k]);
                }
                endIndex++;
                System.out.print("]");
                System.out.println();
            }
            //startIndex++;
        }
    }

    public static void main(String[] args) {
        FindAllSubstrings pm = new FindAllSubstrings();
        int A[] = {1, 2, 3, 4, 5};

        pm.generateAllSubStrings(A);

    }
}
