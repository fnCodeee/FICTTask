public class main {
    public static void main(String[] args) {

        int [][][] nilai = {
            {
                { 90, 74, 12},
                { 70, 14, 23},
                { 71, 56, 28},
            },
            {
                { 730, 122, 324},
                { 904, 742, 122},
                { 901, 374, 212},
            },
        };


        // for(int i = 0; i < nilai.length; i++) {
        //     for(int j = 0; j < nilai[i].length; j++) {
        //         for(int k = 0; k < nilai[i].length; k++) {
        //             // System.out.println("tingkat : " + nilai[i][0][0]);
        //             System.out.println("tingkat 1 : " + nilai[i][j][k]);

        //         }
        //         // System.out.println("tingkat 2 : " + nilai[i][0][0]);
        //     }
        //     // System.out.println("tingkat 1 : " + nilai[i][j][k]);
        // };

        // array
        // System.out.println("\n\nArray: " + nilai[1][1][2]);
        
        // array declaration
        int [][] nilai02 = new int [3][3];
        nilai02[0][0] = 90;
        nilai02[0][1] = 80;
        nilai02[0][2] = 70;

        System.out.println("Declaration array 02");
        System.out.println(nilai02 [0][0]);
        System.out.println(nilai02 [0][1]);
        System.out.println(nilai02 [0][2]);

        // nilai 3:
        int nilai03[][] = { 
                { 90, 74, 12},
                { 70, 14, 23},
                { 71, 56, 28},
        };
        for (int i = 0; i < nilai03.length; i++){
            System.out.printf("\nnilai %d: %d\n", i+1, nilai03[i][0]);
        }
     }
}
