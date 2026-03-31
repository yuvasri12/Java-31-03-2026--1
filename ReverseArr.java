public class ReverseArr {
    public static void main(String[] args) {
        int [] a = {7,6,5,9,4,10};
        int start = 0;
        int end = a.length-1;
        while (start < end){
            int temp = a[start];
            a [start]=a[end];
            a[end]=temp;
            start++;
            end--;
        }
        int[]b=new int[a.length];
        for (int i = 0; i <a.length ; i++) {
            for (int j = 0; j < b.length; j++) {
                if (b[i] >b[j]){
                    int temp = b[i];
                    b[i] = b[j];
                    b[j] = temp;
                }
            }
                    }
        System.out.println("reverse array");
        for (int x:a)
            System.out.print(x + "");
        System.out.println();
    }

}
