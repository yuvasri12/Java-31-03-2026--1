public class twoDarr{
    public static void main(String[] args) {
        int marks[][] = new int[3][4];
        marks[0][0]=75;
        marks[0] [1]=35;
        marks[0][2]=45;
        marks[0][3]=55;

        marks[1][0]=35;
        marks[1][1]=36;
        marks[1][2]=37;
        marks[1][3]=38;

        marks[2][0]=50;
        marks[2][1]=51;
        marks[2][2]=52;
        marks[2][3]=53;

//        marks[3][0] = 100;


        for (int row = 0;  row <3 ; row++) {
            for (int col =0; col< 4; col++ ){
                System.out.print(marks[row][col]+" "+" ");
            }
            System.out.println(" ");
        }
    }
}
