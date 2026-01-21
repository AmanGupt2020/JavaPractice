public class ArrayFrequency {

   public static void main(String[] args) {
        int[] array1= {1,3,3,4,4,4,6,6};
       int row=0, col=0;
        for(int i=0;i<array1.length-1;i++){
            for(int j=i+1;j<array1.length;j++){
                if(array1[i]>array1[j]){
                    int temp= array1[i];
                    array1[i]=array1[j];
                    array1[j]=temp;
                }
            }
        }

        int[][] array2= new int[array1.length][2];
        for(int i=0;i<array1.length;i++){
            int x=array1[i];
            int count=0;
            for(int j=i;j<array1.length;j++){
                if(x==array1[j]){
                    count++;
                }
            }
                array2[row][col]= array1[i];
                array2[row][col+1]= count;
                row++;
                col=0;
                i=i+count-1;
            }
   //    {1-1,3-2,4-3,6-2} //i=0;j=1 [0][1]<[1][1]
       for (int i=0;i<row-1;i++){
           for (int j=i+1;j<row;j++){
               if(array2[i][1]<array2[j][1]) {
               int temp1 = array2[i][0];
               int temp2 = array2[i][1];
               array2[i][0] = array2[j][0];
               array2[i][1] = array2[j][1];
               array2[j][0] = temp1;
               array2[j][1] = temp2;
           }
           }
       }
       for(int i=0;i<row;i++){
           while (array2[i][1]!=0){
               System.out.print(array2[i][0]+" ");
               array2[i][1]--;
           }
       }
    }

}
